package v4;

/* loaded from: classes11.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public final Object f378195a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f378196b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f378197c;

    /* renamed from: d, reason: collision with root package name */
    public int f378198d;

    public z(Object obj) {
        this.f378195a = obj;
    }

    public void a() {
        boolean z16 = this.f378196b;
        Object obj = this.f378195a;
        if (z16) {
            throw new IllegalStateException("detach() called when detach() had already been called for: " + obj);
        }
        if (!this.f378197c) {
            this.f378196b = true;
        } else {
            throw new IllegalStateException("detach() called when sendResult() had already been called for: " + obj);
        }
    }

    public boolean b() {
        return this.f378196b || this.f378197c;
    }

    public abstract void c(Object obj);

    public void d(Object obj) {
        if (this.f378197c) {
            throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f378195a);
        }
        this.f378197c = true;
        c(obj);
    }
}
