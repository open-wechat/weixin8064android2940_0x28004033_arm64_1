package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final q f85276d = new q();

    public q() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_wxa_enable_mark_snapshot_not_need, zA);
        }
        return Boolean.valueOf(zA);
    }
}
