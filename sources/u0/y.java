package u0;

import j1.d5;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f368677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d5 d5Var) {
        super(1);
        this.f368677d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2.e0 graphicsLayer = (a2.e0) obj;
        kotlin.jvm.internal.o.g(graphicsLayer, "$this$graphicsLayer");
        ((a2.x0) graphicsLayer).f755f = ((Number) this.f368677d.getValue()).floatValue();
        return oh5.f0.f319900a;
    }
}
