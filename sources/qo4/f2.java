package qo4;

/* loaded from: classes3.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f2 f338504d = new f2();

    public f2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        long jBa = 604800000;
        if (e0Var != null) {
            iw1.d0 d0Var = iw1.d0.clicfg_opensdk_launch_appbrand_cache_data_expire_time;
            oh5.g gVar = g2.f338509a;
            jBa = ((oy1.e) e0Var).Ba(d0Var, 604800000L);
        } else {
            oh5.g gVar2 = g2.f338509a;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSDKLaunchWXMiniProgramHelper", "miniProgramTranslateLinkResultCacheTime:" + jBa, null);
        return Long.valueOf(jBa);
    }
}
