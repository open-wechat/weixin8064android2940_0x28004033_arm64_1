package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class f0 implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367930c;

    /* renamed from: d, reason: collision with root package name */
    public final px1.k f367931d = new d0(this);

    /* renamed from: e, reason: collision with root package name */
    public final q0 f367932e = new e0(this);

    /* renamed from: a, reason: collision with root package name */
    public final d f367928a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367929b = new px1.f(2, "18260", "1002");

    @Override // tx1.p0
    public void a() {
        this.f367929b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367929b.n(2, null);
        WeakReference weakReference = this.f367930c;
        if (weakReference != null) {
            weakReference.clear();
            this.f367930c = null;
        }
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367930c;
        if (weakReference != null) {
            this.f367929b.n(0, (Activity) weakReference.get());
        }
        this.f367928a.h(this.f367931d, this.f367932e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367928a.i();
        this.f367929b.n(1, null);
    }

    public void e(int i16, String str, Activity activity) {
        if ((ex1.a.d() && ex1.a.b()) ? false : true) {
            m2.e("HABBYGE-MALI.FinderProfileMonitor", "FinderProfileMonitor, monitor, dontNeedMonitorFinder true !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.FinderProfileMonitor", "FinderProfileMonitor, monitor: %d, %s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            this.f367930c = new WeakReference(activity);
            hx1.e.a().e(708, str);
        } else if (i16 == 1) {
            hx1.e.a().e(709, str);
        } else if (i16 == 2) {
            hx1.e.a().e(710, str);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(711, str);
        }
    }
}
