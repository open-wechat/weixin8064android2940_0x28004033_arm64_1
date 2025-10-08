package th1;

/* loaded from: classes7.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w0 f364520d;

    /* renamed from: e */
    public final /* synthetic */ ft4.f f364521e;

    /* renamed from: f */
    public final /* synthetic */ v0 f364522f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(w0 w0Var, ft4.f fVar, v0 v0Var) {
        super(1);
        this.f364520d = w0Var;
        this.f364521e = fVar;
        this.f364522f = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof a)) {
            w0 w0Var = this.f364520d;
            if (!w0Var.f364552d.isEmpty()) {
                this.f364521e.v(new e2((o0) ((oh5.l) w0Var.f364552d.get(this.f364522f.f198517c)).f319908e, null, 2, null));
            }
        }
        return oh5.f0.f319900a;
    }
}
