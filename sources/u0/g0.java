package u0;

import j1.d5;

/* loaded from: classes12.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f368587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f368588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f368589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(d5 d5Var, d5 d5Var2, d5 d5Var3) {
        super(1);
        this.f368587d = d5Var;
        this.f368588e = d5Var2;
        this.f368589f = d5Var3;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2.e0 graphicsLayer = (a2.e0) obj;
        kotlin.jvm.internal.o.g(graphicsLayer, "$this$graphicsLayer");
        a2.x0 x0Var = (a2.x0) graphicsLayer;
        x0Var.f755f = ((Number) this.f368587d.getValue()).floatValue();
        d5 d5Var = this.f368588e;
        x0Var.f753d = ((Number) d5Var.getValue()).floatValue();
        x0Var.f754e = ((Number) d5Var.getValue()).floatValue();
        x0Var.f765s = ((a2.i1) this.f368589f.getValue()).f732a;
        return oh5.f0.f319900a;
    }
}
