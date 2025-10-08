package androidx.fragment.app;

/* loaded from: classes12.dex */
public class c3 implements h5.f {

    /* renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.b0 f6947d = null;

    /* renamed from: e, reason: collision with root package name */
    public h5.e f6948e = null;

    public void a(androidx.lifecycle.m mVar) {
        this.f6947d.f(mVar);
    }

    public void b() {
        if (this.f6947d == null) {
            this.f6947d = new androidx.lifecycle.b0(this);
            this.f6948e = new h5.e(this, null);
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        b();
        return this.f6947d;
    }

    @Override // h5.f
    public h5.b getSavedStateRegistry() {
        return this.f6948e.f259109b;
    }
}
