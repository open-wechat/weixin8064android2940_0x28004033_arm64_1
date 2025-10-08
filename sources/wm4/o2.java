package wm4;

import wq4.zu6;

/* loaded from: classes6.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final o2 f393875d = new o2();

    public o2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        zu6 zu6Var = new zu6();
        com.tencent.mm.sdk.platformtools.r4 r4VarFa = v2.f393946d.fa();
        p3 p3Var = p3.f393888a;
        byte[] bArrJ = r4VarFa.j("effect_config");
        if (bArrJ != null) {
            try {
                zu6Var.parseFrom(bArrJ);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        v2 v2Var = v2.f393946d;
        boolean z16 = false;
        v2Var.ma(zu6Var, false);
        new b().j().K(t2.f393932a);
        com.tencent.mm.sdk.platformtools.r4 r4VarFa2 = v2Var.fa();
        p3 p3Var2 = p3.f393888a;
        long j16 = r4VarFa2.getLong("score_cgi_time", 0L);
        if (v2Var.fa().f("cpu_score") && v2Var.fa().f("gpu_score")) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(v2.f393947e, "loadDeviceScore: last:" + j16 + ", hasScore:" + z16, null);
        if (!z16 ? System.currentTimeMillis() - j16 > v2.f393949g : System.currentTimeMillis() - j16 > v2.f393948f) {
            new a().j().K(s2.f393928a);
        }
        return oh5.f0.f319900a;
    }
}
