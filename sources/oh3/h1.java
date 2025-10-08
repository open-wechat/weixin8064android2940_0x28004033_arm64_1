package oh3;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import r53.i3;
import wq4.ab6;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class h1 extends ug0.g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f319703f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f319704g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f319705h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f319703f = oh5.h.a(b1.f319630d);
        this.f319704g = oh5.h.a(f1.f319680d);
        this.f319705h = oh5.h.a(new c1(service));
    }

    public final dm.l I3(String str, String str2, int i16, String str3, String str4) {
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_RecordMsgCDNService";
        lVar.field_mediaId = str;
        lVar.f214948e = true;
        lVar.field_priority = 1;
        lVar.field_needStorage = false;
        lVar.field_totalLen = w6.l(str2);
        lVar.field_aesKey = str3;
        lVar.field_fullpath = str2;
        lVar.field_fileType = i16;
        lVar.field_talker = str4;
        lVar.field_force_aeskeycdn = false;
        lVar.field_trysafecdn = true;
        lVar.field_enable_hitcheck = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFromFavSendFSC", "[record] summersafecdn doJob TYPE_UPLOAD addSendTask field_force_aeskeycdn:%b, type[%d], aesKey[%s], force_aeskeycdn[%b] trysafecdn[%b] enable_hitcheck[%b], mediaId:%s", false, Integer.valueOf(lVar.field_fileType), lVar.field_aesKey, Boolean.valueOf(lVar.field_force_aeskeycdn), Boolean.valueOf(lVar.field_trysafecdn), Boolean.valueOf(lVar.field_enable_hitcheck), lVar.field_mediaId);
        return lVar;
    }

    public final void J3(List list, Map map, Map map2, tl0 tl0Var) {
        LinkedList<zk0> linkedList;
        ab6 ab6Var;
        ab6 ab6Var2;
        String str;
        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null) {
            for (zk0 zk0Var : linkedList) {
                if (vz1.o1.c0(zk0Var.I)) {
                    J3(list, map, map2, zk0Var.f416102p2);
                } else {
                    String str2 = zk0Var.f416107s;
                    if (str2 == null || wk5.n0.K(str2)) {
                        ab6Var = null;
                    } else {
                        ab6Var = new ab6();
                        ab6Var.f394609e = zk0Var.f416107s;
                        ab6Var.f394610f = zk0Var.f416111u;
                        ab6Var.f394611g = zk0Var.I;
                        ab6Var.f394612h = (int) zk0Var.R;
                        String str3 = zk0Var.T;
                        boolean z16 = x8.f182599a;
                        if (str3 == null) {
                            str3 = "";
                        }
                        ab6Var.f394608d = str3.hashCode();
                    }
                    String str4 = zk0Var.f416085h;
                    if (str4 == null || wk5.n0.K(str4)) {
                        ab6Var2 = null;
                    } else {
                        ab6Var2 = new ab6();
                        ab6Var2.f394609e = zk0Var.f416085h;
                        ab6Var2.f394610f = zk0Var.f416093m;
                        ab6Var2.f394611g = 2;
                        ab6Var2.f394612h = (int) zk0Var.f416118x0;
                        String str5 = zk0Var.T;
                        boolean z17 = x8.f182599a;
                        ab6Var2.f394608d = (str5 != null ? str5 : "").concat("@thumb").hashCode();
                    }
                    if (ab6Var2 != null) {
                        map.put(Integer.valueOf(ab6Var2.f394608d), zk0Var);
                        list.add(ab6Var2);
                        StringBuilder sb6 = new StringBuilder("add thumb cdnitem, clientId:");
                        sb6.append(ab6Var2.f394608d);
                        sb6.append(" dataID:");
                        sb6.append(zk0Var.T);
                        sb6.append(" datatype:");
                        sb6.append(ab6Var2.f394611g);
                        sb6.append(" dataurl:");
                        sb6.append(zk0Var.f416107s);
                        sb6.append(" size:");
                        str = " dataurl:";
                        sb6.append(zk0Var.R);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFromFavSendFSC", sb6.toString(), null);
                    } else {
                        str = " dataurl:";
                    }
                    if (ab6Var != null) {
                        map2.put(Integer.valueOf(ab6Var.f394608d), zk0Var);
                        list.add(ab6Var);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFromFavSendFSC", "add data cdnitem, clientId:" + ab6Var.f394608d + " dataID:" + zk0Var.T + " datatype:" + ab6Var.f394611g + str + zk0Var.f416107s + " size:" + zk0Var.R, null);
                    }
                }
            }
        }
    }

    public final void K3(tl0 tl0Var) {
        LinkedList<zk0> linkedList;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            return;
        }
        for (zk0 zk0Var : linkedList) {
            if (vz1.o1.c0(zk0Var.I)) {
                K3(zk0Var.f416102p2);
                tl0 tl0Var2 = zk0Var.f416102p2;
                if (tl0Var2 != null) {
                    zk0Var.E0(g2.N(tl0Var2.f410846q, tl0Var2.f410848s, "", tl0Var2, tl0Var2.f410838f));
                }
            }
        }
    }

    public final void L3() {
        us4.i.d((LifecycleScope) ((oh5.n) this.f319705h).getValue(), null, new d1(this, null), 1, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:59|(1:271)|60|61|273|62|(1:64)(8:65|66|67|74|(5:76|(3:79|(6:81|(3:83|(1:89)(1:88)|(4:103|102|104|105)(6:91|(1:97)(1:96)|(3:99|(1:101)|105)(0)|102|104|105))(1:106)|107|(3:109|(1:115)(1:114)|(2:128|129)(4:117|(1:123)(1:122)|(0)(1:127)|129))|(2:131|281)(2:132|280)|133)(3:279|134|135)|77)|278|136|(2:138|139))(1:140)|141|57|(3:142|143|(5:145|(2:147|(4:149|(2:151|(1:153)(1:154))(2:155|(1:157)(1:158))|159|(1:161)(6:162|163|(1:165)(1:166)|167|171|(4:173|(1:175)(1:176)|177|178)(2:179|(1:181)(7:182|183|(2:185|(3:188|143|(3:195|196|(5:198|(2:200|(2:202|(1:204)(6:205|206|(1:208)(1:209)|210|214|(4:216|(1:218)(1:219)|220|221)(2:222|(1:224)(7:225|226|(2:228|(3:231|196|(18:238|(1:240)(1:241)|242|244|(1:246)(1:247)|(1:250)|251|(1:253)(1:254)|255|(1:257)|258|(1:260)|261|(1:263)(1:264)|265|(1:267)(1:268)|269|270)(0)))|232|(1:234)(1:235)|236|237))))(1:211))(1:212)|213|214|(0)(0))(0))(0)))|189|(1:191)(1:192)|193|194))))(1:168))(1:169)|170|171|(0)(0))(0))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x02c6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02d7, code lost:
    
        r11 = r1;
        r8 = r15;
        r12 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r23;
        r10 = r26;
        r9 = r28;
        r15 = r29;
        r14 = r30;
        r13 = r31;
        r23 = r6;
        r6 = r24;
        r24 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02f3, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r13, "cgi errCode:" + r0.f23798f + " errType:" + r0.f23797e + " errMsg:" + r0.f23799g, null);
        r0 = r10;
        r10 = r15;
        r2 = r24;
        r1 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0953  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x09d2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0a6e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0ab9  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0bb3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0bdb  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0be6  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v20, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v88 */
    /* JADX WARN: Type inference failed for: r5v89 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x07dd -> B:183:0x07ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0a26 -> B:226:0x0a2f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x02a0 -> B:66:0x02bd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M3(mh3.b0 r39, kotlin.coroutines.Continuation r40) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 3084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.h1.M3(mh3.b0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void N3(mh3.b0 b0Var) {
        i8 i8VarN = sn0.g0.U0.n(b0Var.field_toUser, b0Var.field_msgId);
        if (i8VarN != null) {
            i8VarN.C1(5);
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().sb(b0Var.field_msgId, i8VarN);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(dm.l r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.h1.O3(dm.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
