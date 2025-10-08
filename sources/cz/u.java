package cz;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f206978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(f0 f0Var) {
        super(0);
        this.f206978d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("EcsWeShopMgr", "on fetchDataTrigger", null);
        f0 f0Var = this.f206978d;
        f0.aa(f0Var, f0Var.f206934m.incrementAndGet());
        return oh5.f0.f319900a;
    }
}
