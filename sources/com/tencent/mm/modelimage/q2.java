package com.tencent.mm.modelimage;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q2 f67036d = new q2();

    public q2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.c0.clicfg_android_wxa_image_by_msg_content, zA);
        }
        Boolean boolValueOf = Boolean.valueOf(zA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaInfoMsgHelper", "wxaImageByMsgContent: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
