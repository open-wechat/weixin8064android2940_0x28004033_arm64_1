package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class z implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367999c;

    /* renamed from: d, reason: collision with root package name */
    public final px1.k f368000d = new x(this);

    /* renamed from: e, reason: collision with root package name */
    public final q0 f368001e = new y(this);

    /* renamed from: a, reason: collision with root package name */
    public final d f367997a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367998b = new px1.f(4, "18260", "1004");

    @Override // tx1.p0
    public void a() {
        this.f367998b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367998b.n(2, null);
        WeakReference weakReference = this.f367999c;
        if (weakReference != null) {
            weakReference.clear();
            this.f367999c = null;
        }
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367999c;
        if (weakReference != null) {
            this.f367998b.n(0, (Activity) weakReference.get());
        }
        this.f367997a.h(this.f368000d, this.f368001e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367997a.i();
        this.f367998b.n(1, null);
    }

    public void e(int i16, String str, Activity activity) {
        if ((ex1.a.d() && ex1.a.b()) ? false : true) {
            m2.e("HABBYGE-MALI.FinderLikeMonitor", "FinderLikeMonitor, monitor, dontNeedMonitorFinder true !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.FinderLikeMonitor", "FinderLikeMonitor, monitor: %d, %s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            this.f367999c = new WeakReference(activity);
            hx1.e.a().e(724, str);
        } else if (i16 == 1) {
            hx1.e.a().e(725, str);
        } else if (i16 == 2) {
            hx1.e.a().e(726, str);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(727, str);
        }
    }
}
