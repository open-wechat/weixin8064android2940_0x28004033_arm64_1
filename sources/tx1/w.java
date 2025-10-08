package tx1;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.jsapi.i4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class w implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367992c;

    /* renamed from: a, reason: collision with root package name */
    public final d f367990a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367991b = new px1.f(13, "18260", "1013");

    /* renamed from: d, reason: collision with root package name */
    public final u f367993d = new u(this);

    /* renamed from: e, reason: collision with root package name */
    public final v f367994e = new v(this);

    @Override // tx1.p0
    public void a() {
        this.f367991b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367991b.n(2, null);
        WeakReference weakReference = this.f367992c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f367992c = null;
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367992c;
        if (weakReference != null) {
            this.f367991b.n(0, weakReference != null ? (Activity) weakReference.get() : null);
        }
        this.f367990a.h(this.f367993d, this.f367994e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367990a.i();
        this.f367991b.n(1, null);
    }

    public final void e(int i16, String aName, Activity activity) {
        kotlin.jvm.internal.o.g(aName, "aName");
        m2.j("HABBYGE-MALI.FinderLbsMonitor", "monitor: %d, %s", Integer.valueOf(i16), aName);
        if (i16 == 0) {
            if (activity != null) {
                this.f367992c = new WeakReference(activity);
            }
            hx1.e.a().e(744, aName);
        } else if (i16 == 1) {
            hx1.e.a().e(745, aName);
        } else if (i16 == 2) {
            hx1.e.a().e(746, aName);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(i4.CTRL_INDEX, aName);
        }
    }
}
