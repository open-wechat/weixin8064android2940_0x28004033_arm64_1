package aw0;

import com.tencent.mm.autogen.mmdata.rpt.PreloadVideoInfoStruct;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.Map;
import nt0.g9;
import nt0.o9;

/* loaded from: classes7.dex */
public class a2 implements s0 {

    /* renamed from: a */
    public final LinkedList f9677a = new LinkedList();

    /* renamed from: b */
    public long f9678b = 0;

    /* renamed from: c */
    public int f9679c = 0;

    /* renamed from: d */
    public int f9680d = 0;

    /* renamed from: e */
    public boolean f9681e = false;

    /* renamed from: f */
    public boolean f9682f = false;

    /* renamed from: g */
    public boolean f9683g = false;

    /* renamed from: h */
    public boolean f9684h = false;

    /* renamed from: i */
    public t0 f9685i = null;

    /* renamed from: j */
    public long f9686j = 0;

    public a2() {
        z1 z1Var = new z1(this);
        if3.i iVar = (if3.i) ((q70.k) bv4.n0.c(q70.k.class));
        iVar.getClass();
        if (iVar.f269771d == null) {
            iVar.f269771d = z1Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(aw0.a2 r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.a2.b(aw0.a2, int, int):boolean");
    }

    public static boolean c(a2 a2Var, i8 i8Var, PBool pBool) {
        int i16;
        int iO;
        a2Var.getClass();
        if (i8Var == null) {
            pBool.value = true;
        } else {
            t2 t2VarG = b3.g(i8Var.I0());
            if (t2VarG != null && t2VarG.i()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d it finish download all file[%s], needn't preload", Integer.valueOf(a2Var.hashCode()), t2VarG.d());
                Map mapC = da.c(t2VarG.g(), "msg", null);
                String str = (String) mapC.get(".msg.videomsg.$newmd5");
                String str2 = (String) mapC.get(".msg.videomsg.$cdnvideourl");
                boolean zE4 = com.tencent.mm.storage.d3.E4(t2VarG.h());
                int i17 = zE4 ? 2 : 1;
                long j16 = t2VarG.f9969f;
                if (com.tencent.mm.storage.d3.E4(t2VarG.h())) {
                    ao1.e eVar = (ao1.e) bv4.n0.c(ao1.e.class);
                    String strH = t2VarG.h();
                    ((nt0.t1) eVar).getClass();
                    iO = nt0.s1.o(strH);
                } else {
                    iO = 0;
                }
                a2Var.f(str, i17, j16, t2VarG.e(), t2VarG.h(), iO, str2, "", "");
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(354L, 146L, 1L, false);
                if (zE4) {
                    g0Var.idkeyStat(354L, 126L, 1L, false);
                } else {
                    g0Var.idkeyStat(354L, 125L, 1L, false);
                }
                pBool.value = true;
            } else if (a2Var.h(i8Var.V0())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d use new preload strategy", Integer.valueOf(a2Var.hashCode()));
                pBool.value = true;
            } else {
                if (System.currentTimeMillis() - i8Var.getCreateTime() >= 86400000) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d more than 1 day don't preload", Integer.valueOf(a2Var.hashCode()));
                    pBool.value = true;
                } else if (a2Var.d(true)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d check c2c video preload timestamp[%d]", Integer.valueOf(a2Var.hashCode()), Long.valueOf(a2Var.f9678b));
                    pBool.value = false;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d check c2c video preload %d %s", Integer.valueOf(a2Var.hashCode()), Long.valueOf(i8Var.getMsgId()), i8Var.G);
                    o9 o9VarW = g9.w(i8Var.G);
                    if (o9VarW == null) {
                        pBool.value = true;
                    } else {
                        if (a2Var.h(i8Var.V0())) {
                            i16 = 1;
                        } else if (o9VarW.f314383t <= 0) {
                            pBool.value = true;
                        } else if (mu0.b.a(o9VarW.f314385v)) {
                            pBool.value = false;
                        } else if (w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                            i16 = o9VarW.f314384u & 1;
                        } else if (w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                            i16 = o9VarW.f314384u & 2;
                        } else if (w4.p(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                            i16 = o9VarW.f314384u & 4;
                        } else {
                            pBool.value = false;
                        }
                        if (i16 > 0) {
                            pBool.value = false;
                            return true;
                        }
                        pBool.value = false;
                    }
                }
            }
        }
        return false;
    }

    @Override // aw0.s0
    public void a(t0 t0Var, boolean z16, int i16, int i17) {
        if (t0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadVideoService", "%d on preload finish but scene is null?", Integer.valueOf(hashCode()));
            return;
        }
        if (this.f9685i != t0Var) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PreloadVideoService", "%d on preload finish, but scene callback not same object.", Integer.valueOf(hashCode()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d preload video[%s] finish success[%b] range[%d, %d]", Integer.valueOf(hashCode()), t0Var.c(), Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17));
        ((rd5.t0) rd5.t0.f344539d).g(new y1(this, t0Var));
    }

    public boolean d(boolean z16) {
        int iSa;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_HAD_PRELOAD_TIME_LONG;
        long jLongValue = ((Long) r2VarD.m(y2Var, -1L)).longValue();
        this.f9678b = jLongValue;
        boolean z17 = x8.f182599a;
        if (System.currentTimeMillis() - jLongValue >= 86400000) {
            this.f9678b = System.currentTimeMillis();
            rg0.j1.u().d().x(y2Var, Long.valueOf(this.f9678b));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_C2C_HAD_PRELOAD_COUNT_INT, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_HAD_PRELOAD_COUNT_INT, 0);
            this.f9684h = false;
            this.f9683g = false;
        }
        this.f9679c = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_C2C_HAD_PRELOAD_COUNT_INT, 0)).intValue();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SNS_HAD_PRELOAD_COUNT_INT, 0)).intValue();
        this.f9680d = iIntValue;
        if (z16) {
            iIntValue = this.f9679c;
            iSa = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("C2CMaxPreloadVideo", 100);
        } else {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_timeline_max_preload, 1000);
        }
        int i16 = iSa > 0 ? iSa : 1000;
        boolean z18 = iIntValue >= i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d check more preload count result[%b] config[%d] hadPreloadCount[%d %d %d] ", Integer.valueOf(hashCode()), Boolean.valueOf(z18), Integer.valueOf(i16), Integer.valueOf(iIntValue), Integer.valueOf(this.f9679c), Integer.valueOf(this.f9680d));
        if (z18) {
            if (z16) {
                if (!this.f9683g) {
                    this.f9683g = true;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 127L, 1L, false);
                }
            } else if (!this.f9684h) {
                this.f9684h = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 128L, 1L, false);
            }
        }
        return z18;
    }

    public void e(boolean z16) {
        if (z16) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_C2C_HAD_PRELOAD_COUNT_INT;
            this.f9679c = ((Integer) r2VarD.m(y2Var, 0)).intValue() + 1;
            rg0.j1.u().d().x(y2Var, Integer.valueOf(this.f9679c));
            return;
        }
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_SNS_HAD_PRELOAD_COUNT_INT;
        this.f9680d = ((Integer) r2VarD2.m(y2Var2, 0)).intValue() + 1;
        rg0.j1.u().d().x(y2Var2, Integer.valueOf(this.f9680d));
    }

    public void f(String str, int i16, long j16, String str2, String str3, int i17, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(x8.i1());
        stringBuffer.append(",");
        stringBuffer.append(x8.i1());
        stringBuffer.append(",0,");
        stringBuffer.append(str);
        stringBuffer.append(",");
        stringBuffer.append(i16);
        stringBuffer.append(",0,");
        stringBuffer.append(j16);
        stringBuffer.append(",,");
        stringBuffer.append(str2);
        stringBuffer.append(",");
        stringBuffer.append(str3);
        stringBuffer.append(",");
        stringBuffer.append(i17);
        stringBuffer.append(",");
        stringBuffer.append(str4);
        stringBuffer.append(",");
        stringBuffer.append(str5);
        stringBuffer.append(",");
        stringBuffer.append(xa4.c.a(str6));
        new PreloadVideoInfoStruct(stringBuffer.toString()).k();
    }

    public void g() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d stop download", Integer.valueOf(hashCode()));
        ((rd5.t0) rd5.t0.f344539d).g(new w1(this));
    }

    public final boolean h(String str) {
        ((if3.i) ((q70.k) bv4.n0.c(q70.k.class))).getClass();
        ff3.i iVar = ff3.k.f228714a;
        if (str == null) {
            str = "";
        }
        return iVar.c(3, str) != 0;
    }
}
