package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class l0 implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367958c;

    /* renamed from: d, reason: collision with root package name */
    public final px1.k f367959d = new j0(this);

    /* renamed from: e, reason: collision with root package name */
    public final q0 f367960e = new k0(this);

    /* renamed from: a, reason: collision with root package name */
    public final d f367956a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367957b = new px1.f(1, "18260", "1001");

    @Override // tx1.p0
    public void a() {
        this.f367957b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367957b.n(2, null);
        WeakReference weakReference = this.f367958c;
        if (weakReference != null) {
            weakReference.clear();
            this.f367958c = null;
        }
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367958c;
        if (weakReference != null) {
            this.f367957b.n(0, (Activity) weakReference.get());
        }
        this.f367956a.h(this.f367959d, this.f367960e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367956a.i();
        this.f367957b.n(1, null);
    }

    public void e(int i16, String str, Activity activity) {
        if ((ex1.a.d() && ex1.a.b()) ? false : true) {
            m2.e("HABBYGE-MALI.FinderTimelineMonitor", "FinderTimelineMonitor, monitor, dontNeedMonitorFinder true !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.FinderTimelineMonitor", "FinderTimelineMonitor, monitor: %d, %s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            this.f367958c = new WeakReference(activity);
            hx1.e.a().e(704, str);
        } else if (i16 == 1) {
            hx1.e.a().e(705, str);
        } else if (i16 == 2) {
            hx1.e.a().e(706, str);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(707, str);
        }
    }
}
