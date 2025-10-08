package w0;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f388085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0.o f388086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(boolean z16, y0.o oVar) {
        super(3);
        this.f388085d = z16;
        this.f388086e = oVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-618949501);
        w0 w0Var = new w0((h2.b) y0Var.i(androidx.compose.ui.platform.m2.f6325j));
        p2.f fVar = y1.b0.f428635a;
        androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
        v1.t tVarA = v1.m.a(new y1.c0(w0Var, e3Var), e3Var, new v0(this.f388086e, this.f388085d));
        y0Var.o(false);
        return tVarA;
    }
}
