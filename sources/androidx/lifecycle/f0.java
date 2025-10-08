package androidx.lifecycle;

/* loaded from: classes11.dex */
public abstract class f0 {

    /* renamed from: d, reason: collision with root package name */
    public final k0 f7298d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7299e;

    /* renamed from: f, reason: collision with root package name */
    public int f7300f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f7301g;

    public f0(g0 g0Var, k0 k0Var) {
        this.f7301g = g0Var;
        this.f7298d = k0Var;
    }

    public void a(boolean z16) {
        if (z16 == this.f7299e) {
            return;
        }
        this.f7299e = z16;
        int i16 = z16 ? 1 : -1;
        g0 g0Var = this.f7301g;
        g0Var.changeActiveCounter(i16);
        if (this.f7299e) {
            g0Var.dispatchingValue(this);
        }
    }

    void b() {
    }

    boolean c(y yVar) {
        return false;
    }

    public abstract boolean d();
}
