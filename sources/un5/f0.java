package un5;

/* loaded from: classes14.dex */
public class f0 extends rn5.r {

    /* renamed from: h */
    public int f374464h;

    /* renamed from: i */
    public boolean f374465i;

    /* renamed from: m */
    public final /* synthetic */ rn5.r f374466m;

    /* renamed from: n */
    public final /* synthetic */ g0 f374467n;

    public f0(g0 g0Var, rn5.r rVar) {
        this.f374467n = g0Var;
        this.f374466m = rVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        if (this.f347602d.f394052e) {
            return;
        }
        int i16 = this.f374464h;
        int i17 = i16 + 1;
        this.f374464h = i17;
        int i18 = this.f374467n.f374468a;
        if (i16 < i18) {
            boolean z16 = i17 == i18;
            this.f374466m.a(obj);
            if (!z16 || this.f374465i) {
                return;
            }
            this.f374465i = true;
            try {
                this.f374466m.d();
            } finally {
                c();
            }
        }
    }

    @Override // rn5.m
    public void d() {
        if (this.f374465i) {
            return;
        }
        this.f374465i = true;
        this.f374466m.d();
    }

    @Override // rn5.r
    public void h(rn5.n nVar) {
        this.f374466m.h(new e0(this, nVar));
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        if (this.f374465i) {
            return;
        }
        this.f374465i = true;
        try {
            this.f374466m.onError(th6);
        } finally {
            c();
        }
    }
}
