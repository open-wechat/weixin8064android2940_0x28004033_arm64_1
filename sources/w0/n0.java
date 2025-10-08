package w0;

/* loaded from: classes12.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f387989d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.x0 f387990e;

    /* renamed from: f */
    public final /* synthetic */ j1.u2 f387991f;

    /* renamed from: g */
    public final /* synthetic */ y0.o f387992g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(boolean z16, kotlinx.coroutines.x0 x0Var, j1.u2 u2Var, y0.o oVar) {
        super(1);
        this.f387989d = z16;
        this.f387990e = x0Var;
        this.f387991f = u2Var;
        this.f387992g = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        if (!this.f387989d) {
            kotlinx.coroutines.l.d(this.f387990e, null, null, new l0(this.f387991f, this.f387992g, null), 3, null);
        }
        return new m0();
    }
}
