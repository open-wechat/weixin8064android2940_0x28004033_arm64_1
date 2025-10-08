package gu;

/* loaded from: classes4.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f255978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(g2 g2Var) {
        super(0);
        this.f255978d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_expose_warm_up_engine_group, 1) == 1);
        boolean zBooleanValue = boolValueOf.booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f255978d.f255918d, "alwaysWarmUpEngineGroup " + zBooleanValue, null);
        return boolValueOf;
    }
}
