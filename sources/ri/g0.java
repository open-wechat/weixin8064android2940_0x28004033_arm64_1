package ri;

/* loaded from: classes11.dex */
public abstract class g0 implements lh.a {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f346037d = false;

    @Override // lh.a
    public void a(boolean z16) {
    }

    public void d() {
        vi.j.c("Matrix.Tracer", "[onAlive] %s", getClass().getName());
    }

    public final synchronized void e() {
        if (this.f346037d) {
            this.f346037d = false;
            f();
        }
    }

    public void f() {
        vi.j.c("Matrix.Tracer", "[onDead] %s", getClass().getName());
    }

    public final synchronized void g() {
        if (!this.f346037d) {
            this.f346037d = true;
            d();
        }
    }
}
