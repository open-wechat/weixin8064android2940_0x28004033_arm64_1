package un5;

/* loaded from: classes14.dex */
public class b0 extends rn5.r {

    /* renamed from: h */
    public final /* synthetic */ Thread f374444h;

    /* renamed from: i */
    public final /* synthetic */ c0 f374445i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, rn5.r rVar, Thread thread) {
        super(rVar, true);
        this.f374445i = c0Var;
        this.f374444h = thread;
    }

    @Override // rn5.m
    public void a(Object obj) {
        this.f374445i.f374447d.a(obj);
    }

    @Override // rn5.m
    public void d() {
        c0 c0Var = this.f374445i;
        try {
            c0Var.f374447d.d();
        } finally {
            c0Var.f374448e.c();
        }
    }

    @Override // rn5.r
    public void h(rn5.n nVar) {
        this.f374445i.f374447d.h(new a0(this, nVar));
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        c0 c0Var = this.f374445i;
        try {
            c0Var.f374447d.onError(th6);
        } finally {
            c0Var.f374448e.c();
        }
    }
}
