package v55;

/* loaded from: classes9.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f378906a = null;

    public abstract Object a();

    public final Object b() {
        if (this.f378906a == null) {
            synchronized (this) {
                if (this.f378906a == null) {
                    this.f378906a = a();
                }
            }
        }
        return this.f378906a;
    }

    public final boolean c() {
        boolean z16 = true;
        if (this.f378906a != null) {
            return true;
        }
        synchronized (this) {
            if (this.f378906a == null) {
                z16 = false;
            }
        }
        return z16;
    }

    public final void reset() {
        if (this.f378906a != null) {
            synchronized (this) {
                if (this.f378906a != null) {
                    this.f378906a = null;
                }
            }
        }
    }
}
