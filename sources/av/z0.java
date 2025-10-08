package av;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f9504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a2 a2Var) {
        super(0);
        this.f9504d = a2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_expose_warm_up_engine_group, 1) == 1);
        boolean zBooleanValue = boolValueOf.booleanValue();
        m2.j(this.f9504d.f9372d, "alwaysWarmUpEngineGroup " + zBooleanValue, null);
        return boolValueOf;
    }
}
