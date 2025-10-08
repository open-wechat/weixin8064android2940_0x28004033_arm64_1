package v55;

import java.util.Objects;

/* loaded from: classes8.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f378999a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f379000b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f379001c;

    public x0(w0 w0Var, v0 v0Var) {
        this.f378999a = w0Var;
        this.f379000b = v0Var;
    }

    public static x0 a(w0 w0Var, v0 v0Var) {
        Objects.requireNonNull(w0Var);
        Objects.requireNonNull(v0Var);
        return new x0(w0Var, v0Var);
    }

    public final Object b() {
        if (this.f379001c == null) {
            synchronized (this) {
                if (this.f379001c == null) {
                    this.f379001c = this.f378999a.a();
                }
            }
        }
        return this.f379001c;
    }

    public final void c() {
        Object obj;
        v0 v0Var;
        synchronized (this) {
            obj = this.f379001c;
            this.f379001c = null;
        }
        if (obj == null || (v0Var = this.f379000b) == null) {
            return;
        }
        v0Var.a(obj);
    }
}
