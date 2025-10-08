package q23;

import org.json.JSONException;

/* loaded from: classes8.dex */
public final class g implements fg.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332592a;

    public g(b1 b1Var) {
        this.f332592a = b1Var;
    }

    @Override // fg.a0
    public void a(String exception, String stack, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(exception, "exception");
        kotlin.jvm.internal.o.g(stack, "stack");
        this.f332592a.J(exception, stack, "MagicBrush");
    }

    @Override // fg.a0
    public void c(String output) {
        kotlin.jvm.internal.o.g(output, "output");
        this.f332592a.f332559g.i(wk5.p0.y0(output, 500000));
    }
}
