package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class i0 implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367944c;

    /* renamed from: d, reason: collision with root package name */
    public final px1.k f367945d = new g0(this);

    /* renamed from: e, reason: collision with root package name */
    public final q0 f367946e = new h0(this);

    /* renamed from: a, reason: collision with root package name */
    public final d f367942a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367943b = new px1.f(5, "18260", "1005");

    @Override // tx1.p0
    public void a() {
        this.f367943b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367943b.n(2, null);
        WeakReference weakReference = this.f367944c;
        if (weakReference != null) {
            weakReference.clear();
            this.f367944c = null;
        }
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367944c;
        if (weakReference != null) {
            this.f367943b.n(0, (Activity) weakReference.get());
        }
        this.f367942a.h(this.f367945d, this.f367946e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367942a.i();
        this.f367943b.n(1, null);
    }

    public void e(int i16, String str, Activity activity) {
        if ((ex1.a.d() && ex1.a.b()) ? false : true) {
            m2.e("HABBYGE-MALI.FinderSearchMonitor", "FinderSearchMonitor, monitor, dontNeedMonitorFinder true !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.FinderSearchMonitor", "FinderSearchMonitor, monitor: %d, %s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            this.f367944c = new WeakReference(activity);
            hx1.e.a().e(716, str);
        } else if (i16 == 1) {
            hx1.e.a().e(717, str);
        } else if (i16 == 2) {
            hx1.e.a().e(718, str);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(719, str);
        }
    }
}
