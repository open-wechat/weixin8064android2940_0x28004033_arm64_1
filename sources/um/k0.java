package um;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w0 f374194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(w0 w0Var) {
        super(1);
        this.f374194d = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.c)) {
            w0 w0Var = this.f374194d;
            boolean z16 = w0Var.f374231i;
            if (z16 || w0Var.f374235p) {
                a aVar = new a(true);
                aVar.f374153b = z16;
                aVar.f374154c = w0Var.f374235p;
                dVar.a(aVar);
            } else if (w0Var.f374232m || w0Var.f374236q) {
                a aVar2 = new a(true);
                aVar2.f374155d = w0Var.f374236q;
                dVar.a(aVar2);
            }
        }
        return oh5.f0.f319900a;
    }
}
