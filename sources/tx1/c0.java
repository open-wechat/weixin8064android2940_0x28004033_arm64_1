package tx1;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class c0 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final d f367903a;

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367904b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367905c;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f367906d;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f367907e;

    public c0(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f367903a = new d();
        this.f367904b = new px1.f(12, "18260", "1012");
        this.f367905c = new WeakReference(activity);
        this.f367906d = new a0(this);
        this.f367907e = new b0(this);
    }

    @Override // tx1.p0
    public void a() {
    }

    @Override // tx1.p0
    public void b() {
        WeakReference weakReference = this.f367905c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f367905c = null;
    }

    @Override // tx1.p0
    public void c() {
        this.f367903a.h(this.f367906d, this.f367907e);
        WeakReference weakReference = this.f367905c;
        if (weakReference != null) {
            this.f367904b.n(4, weakReference != null ? (Activity) weakReference.get() : null);
        }
    }

    @Override // tx1.p0
    public void d() {
        this.f367903a.i();
        this.f367904b.n(5, null);
    }
}
