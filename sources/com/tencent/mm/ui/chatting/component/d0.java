package com.tencent.mm.ui.chatting.component;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f187222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var) {
        super(0);
        this.f187222d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_enable_app_msg_wxa_expose_period_stat, zA);
        }
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean zBooleanValue = boolValueOf.booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f187222d.f187393e, "isExposePeriodStatEnabled: " + zBooleanValue, null);
        return boolValueOf;
    }
}
