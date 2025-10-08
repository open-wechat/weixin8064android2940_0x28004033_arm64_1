package tx1;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class t implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final d f367983a;

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367984b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367985c;

    /* renamed from: d, reason: collision with root package name */
    public final r f367986d;

    /* renamed from: e, reason: collision with root package name */
    public final s f367987e;

    public t(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f367983a = new d();
        this.f367984b = new px1.f(11, "18260", "1011");
        this.f367985c = new WeakReference(activity);
        this.f367986d = new r(this);
        this.f367987e = new s(this);
    }

    @Override // tx1.p0
    public void a() {
    }

    @Override // tx1.p0
    public void b() {
        WeakReference weakReference = this.f367985c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f367985c = null;
    }

    @Override // tx1.p0
    public void c() {
        this.f367983a.h(this.f367986d, this.f367987e);
        WeakReference weakReference = this.f367985c;
        if (weakReference != null) {
            this.f367984b.n(4, weakReference != null ? (Activity) weakReference.get() : null);
        }
    }

    @Override // tx1.p0
    public void d() {
        this.f367983a.i();
        this.f367984b.n(5, null);
    }
}
