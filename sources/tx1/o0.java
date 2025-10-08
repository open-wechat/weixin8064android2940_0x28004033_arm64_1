package tx1;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.jsapi.pay.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class o0 implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367972c;

    /* renamed from: d, reason: collision with root package name */
    public final px1.k f367973d = new m0(this);

    /* renamed from: e, reason: collision with root package name */
    public final q0 f367974e = new n0(this);

    /* renamed from: a, reason: collision with root package name */
    public final d f367970a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367971b = new px1.f(3, "18260", "1003");

    @Override // tx1.p0
    public void a() {
        this.f367971b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367971b.n(2, null);
        WeakReference weakReference = this.f367972c;
        if (weakReference != null) {
            weakReference.clear();
            this.f367972c = null;
        }
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367972c;
        if (weakReference != null) {
            this.f367971b.n(0, (Activity) weakReference.get());
        }
        this.f367970a.h(this.f367973d, this.f367974e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367970a.i();
        this.f367971b.n(1, null);
    }

    public void e(int i16, String str, Activity activity) {
        if ((ex1.a.d() && ex1.a.b()) ? false : true) {
            m2.e("HABBYGE-MALI.FinderTopicMonitor", "FinderTopicMonitor, monitor, dontNeedMonitorFinder true !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.FinderTopicMonitor", "FinderTopicMonitor, monitor: %d, %s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            this.f367972c = new WeakReference(activity);
            hx1.e.a().e(712, str);
        } else if (i16 == 1) {
            hx1.e.a().e(713, str);
        } else if (i16 == 2) {
            hx1.e.a().e(v0.CTRL_INDEX, str);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(715, str);
        }
    }
}
