package tx1;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class q implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final d f367976a;

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367977b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367978c;

    /* renamed from: d, reason: collision with root package name */
    public final o f367979d;

    /* renamed from: e, reason: collision with root package name */
    public final p f367980e;

    public q(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f367976a = new d();
        this.f367977b = new px1.f(10, "18260", "1010");
        this.f367978c = new WeakReference(activity);
        this.f367979d = new o(this);
        this.f367980e = new p(this);
    }

    @Override // tx1.p0
    public void a() {
    }

    @Override // tx1.p0
    public void b() {
        WeakReference weakReference = this.f367978c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f367978c = null;
    }

    @Override // tx1.p0
    public void c() {
        this.f367976a.h(this.f367979d, this.f367980e);
        WeakReference weakReference = this.f367978c;
        if (weakReference != null) {
            this.f367977b.n(4, weakReference != null ? (Activity) weakReference.get() : null);
        }
    }

    @Override // tx1.p0
    public void d() {
        this.f367977b.n(5, null);
        this.f367976a.i();
    }
}
