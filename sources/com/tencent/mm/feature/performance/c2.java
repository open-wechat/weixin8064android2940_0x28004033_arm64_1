package com.tencent.mm.feature.performance;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.system.Os;
import com.tencent.shadow.core.common.HostConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tq4.lf;

@cv4.b(dependencies = {sg.k.class, c70.o2.class, com.tencent.mm.feature.performance.api.a.class, c70.f.class})
/* loaded from: classes11.dex */
public class c2 extends bv4.w implements c70.h3 {

    /* renamed from: g */
    public static volatile je3.b f63589g;

    /* renamed from: d */
    public final Runnable f63590d = new j2(this);

    /* renamed from: e */
    public volatile boolean f63591e;

    /* renamed from: f */
    public volatile long f63592f;

    public c2() {
        this.f63591e = com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.m() || com.tencent.mm.sdk.platformtools.a3.v();
        this.f63592f = 0L;
    }

    public c70.b3 aa() {
        return com.tencent.mm.plugin.performance.watchdogs.b0.A;
    }

    public c70.s2 da(String str, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "getBizMemoryStat %s", str);
        return new com.tencent.mm.plugin.performance.watchdogs.i(str, j16);
    }

    public final void fa() {
        ((rd5.t0) rd5.t0.f344539d).j(this.f63590d, 300000L);
    }

    public final void ga() {
        boolean z16 = true;
        boolean zG = pg.a.g(iw1.d0.clicfg_matrix_memory_mallopt_purge, true);
        boolean zG2 = pg.a.g(iw1.d0.clicfg_matrix_memory_mallopt_purge_32_bit, false);
        if (!zG) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "setupMallOpt: disabled", null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.z.f182626k && !zG2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "setupMallOpt: disabled for 32bit", null);
            return;
        }
        f2 f2Var = new f2(this);
        rh.i iVar = rh.i.f345935c;
        iVar.c(f2Var);
        iw1.d0 d0Var = iw1.d0.clicfg_matrix_memory_mallopt_purge_app_bg;
        if (!vs4.c.a() && !lf.f366630k) {
            z16 = false;
        }
        if (pg.a.g(d0Var, z16)) {
            iVar.b(f2Var);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        int iIntValue;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            List<Sensor> sensorList = ((SensorManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("sensor")).getSensorList(-1);
            if (nl.l.c() || nl.l.b()) {
                StringBuilder sb6 = new StringBuilder();
                for (Sensor sensor : sensorList) {
                    String name = sensor.getName();
                    int id6 = sensor.getId();
                    int type = sensor.getType();
                    float power = sensor.getPower();
                    try {
                        iIntValue = ((Integer) sensor.getClass().getDeclaredMethod("getHandle", new Class[0]).invoke(sensor, new Object[0])).intValue();
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.s("HealthStatsHelper", "getSensorHandle err: " + th6.getMessage(), null);
                        iIntValue = 0;
                    }
                    sb6.append(sb6.length() == 0 ? "" : ",");
                    sb6.append(name);
                    sb6.append(":");
                    sb6.append(id6);
                    sb6.append(":");
                    sb6.append(type);
                    sb6.append(":");
                    sb6.append(iIntValue);
                    sb6.append(":");
                    sb6.append(power);
                }
                com.tencent.mm.sdk.platformtools.m2.j("HealthStatsHelper", "Sensors = " + ((Object) sb6), null);
            }
            final Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            if (nl.o.b() || nl.o.c()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    dh.n1 n1VarJ = dh.n1.j(context2);
                    for (Map.Entry entry : dh.n1.f211411c.entrySet()) {
                        linkedHashMap.put("powerItem-" + ((String) entry.getKey()), entry.getValue());
                    }
                    for (Map.Entry entry2 : dh.n1.f211412d.entrySet()) {
                        Double[] dArr = (Double[]) entry2.getValue();
                        int i16 = 0;
                        while (i16 < dArr.length) {
                            Double d16 = dArr[i16];
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append("powerArray-");
                            sb7.append((String) entry2.getKey());
                            sb7.append("-");
                            i16++;
                            sb7.append(i16);
                            linkedHashMap.put(sb7.toString(), d16);
                        }
                    }
                    int iO = dh.m.o();
                    int iG = n1VarJ.g();
                    int length = n1VarJ.f211415a.length;
                    StringBuilder sb8 = new StringBuilder();
                    for (int i17 = 0; i17 < n1VarJ.f211415a.length; i17++) {
                        int i18 = n1VarJ.i(i17);
                        sb8.append(sb8.length() == 0 ? "" : ";");
                        sb8.append(i18);
                    }
                    linkedHashMap.put("resType", dh.n1.f211414f);
                    zn.a.a(1, "powerProfCompat", null, linkedHashMap, String.valueOf(iO), String.valueOf(iG), String.valueOf(length), sb8.toString());
                    nh.u0.e(n1VarJ);
                } catch (Throwable th7) {
                    zn.a.a(1, "powerProfCompat", th7, linkedHashMap, "err", th7.getMessage());
                }
                ((rd5.t0) rd5.t0.f344539d).j(new Runnable() { // from class: nh.u0$$a
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i19;
                        Context context3 = context2;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        p1 p1Var = new p1();
                        try {
                        } catch (Exception unused) {
                        }
                        for (String str : Os.getenv("CUST_POLICY_DIRS").split(":")) {
                            File file = new File(str, "/xml/power_profile.xml");
                            if (file.exists() && file.canRead()) {
                                p1Var.e(context3, file);
                                p1Var.d();
                                linkedHashMap2.put("custom", u0.a("custom", p1Var));
                                try {
                                    p1.f311297b.clear();
                                    p1.f311298c.clear();
                                    p1Var.f(context3, "power_profile");
                                    p1Var.d();
                                    linkedHashMap2.put(HostConstants.FRAMEWORK_APPID, u0.a(HostConstants.FRAMEWORK_APPID, p1Var));
                                } catch (Exception unused2) {
                                }
                                try {
                                    p1.f311297b.clear();
                                    p1.f311298c.clear();
                                    p1Var.f(context3, "power_profile_test");
                                    p1Var.d();
                                    linkedHashMap2.put("test", u0.a("test", p1Var));
                                } catch (Exception unused3) {
                                }
                                zn.a.a(1, "powerProfWatt", null, linkedHashMap2, new String[0]);
                                return;
                            }
                        }
                        throw new FileNotFoundException("/xml/power_profile.xml");
                    }
                }, 10000L);
            }
            rg0.j1.e().k(new k2(this), 2000L);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(46:460|462|(2:464|(8:903|(3:467|(2:470|468)|915)(3:471|(2:474|472)|916)|479|(4:482|(3:905|484|908)(1:907)|906|480)|904|485|(3:488|(8:490|(2:492|(1:494)(2:880|495))(1:499)|500|(2:503|501)|913|504|(5:506|(2:509|507)|914|510|(7:512|(1:514)(2:882|515)|520|(5:522|(1:524)(2:895|526)|525|532|912)(1:530)|531|532|912)(6:519|520|(0)(0)|531|532|912))(2:533|911)|534)(3:910|535|536)|486)|909)(7:478|479|(1:480)|904|485|(1:486)|909))|537|(1:540)|541|(8:560|868|561|(1:563)(2:564|(1:570)(1:569))|867|574|(1:576)(2:577|(1:579)(8:580|901|581|884|582|(2:584|585)|917|586))|549)(6:546|871|547|(2:550|(1:556)(1:555))|870|549)|598|(57:605|876|606|(2:609|(1:611)(2:612|(1:618)(1:617)))|608|622|(1:624)(2:626|(1:628)(5:902|629|886|630|631))|625|643|(4:665|878|666|(1:668)(4:669|(1:671)(2:672|(1:678)(1:677))|877|651))(2:645|(5:647|665|878|666|(0)(0))(6:648|865|649|(2:652|(1:654)(2:655|(1:661)(1:660)))|864|651))|682|(6:707|874|708|(1:710)(1:711)|(1:713)(2:714|(1:716)(2:717|(1:723)(1:722)))|873)(6:687|893|688|(1:690)(1:691)|(1:693)(2:694|(1:696)(2:697|(1:703)(1:702)))|892)|727|(1:729)|730|(1:732)(1:733)|734|(3:899|736|(1:738)(1:739))|740|(1:745)|746|(1:748)(1:749)|750|888|751|(1:753)(2:754|(1:756)(2:757|(1:759)(1:760)))|761|765|(1:767)(3:768|(1:771)|772)|773|(1:775)(1:776)|777|(1:786)(3:779|(1:781)(1:782)|(0)(1:785))|787|(1:789)(2:790|(1:792)(2:793|(1:799)(1:798)))|800|(1:803)|804|(1:806)|807|(1:809)|810|98f|814|(7:816|(1:818)|819|(1:823)|824|(1:826)(1:827)|828)(1:829)|830|(1:834)|835|(3:837|(1:843)(1:842)|844)|845|(1:847)|848|(1:850)(1:851)|852|(1:854)(1:855)|856|857)(1:603)|604|643|(0)(0)|682|(7:684|707|874|708|(0)(0)|(0)(0)|873)(0)|727|(0)|730|(0)(0)|734|(0)|740|(2:743|745)|746|(0)(0)|750|888|751|(0)(0)|761|765|(0)(0)|773|(0)(0)|777|(0)(0)|787|(0)(0)|800|(0)|804|(0)|807|(0)|810|98f|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:763:0x0813, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:764:0x0814, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FDWatchDog", r0, "get resource limit err", new java.lang.Object[0]);
        ql3.f.INSTANCE.idkeyStat(1031, 251, 1, false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:482:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x05aa A[PHI: r12
  0x05aa: PHI (r12v25 int A[IMMUTABLE_TYPE]) = (r12v59 int), (r12v47 int) binds: [B:644:0x054e, B:647:0x0560] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:668:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x05b3 A[Catch: all -> 0x05ed, TryCatch #6 {all -> 0x05ed, blocks: (B:666:0x05ac, B:669:0x05b3, B:671:0x05c2, B:672:0x05c8, B:674:0x05d7, B:677:0x05de, B:678:0x05e5), top: B:878:0x05ac }] */
    /* JADX WARN: Removed duplicated region for block: B:707:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x066e A[Catch: all -> 0x06a8, TryCatch #4 {all -> 0x06a8, blocks: (B:708:0x0660, B:714:0x066e, B:716:0x067e, B:717:0x0684, B:719:0x0693, B:722:0x069a, B:723:0x06a1), top: B:874:0x0660 }] */
    /* JADX WARN: Removed duplicated region for block: B:729:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:767:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x0990 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:899:0x071a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v190, types: [oy1.e] */
    /* JADX WARN: Type inference failed for: r0v202, types: [oy1.e] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v18, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Throwable] */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(final android.content.Context r28) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 2724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.c2.onCreate(android.content.Context):void");
    }
}
