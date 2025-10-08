package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVExporter;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class h implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367937c;

    /* renamed from: d, reason: collision with root package name */
    public final px1.k f367938d = new f(this);

    /* renamed from: e, reason: collision with root package name */
    public final q0 f367939e = new g(this);

    /* renamed from: a, reason: collision with root package name */
    public final d f367935a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367936b = new px1.f(6, "18260", "1006");

    @Override // tx1.p0
    public void a() {
        this.f367936b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367936b.n(2, null);
        WeakReference weakReference = this.f367937c;
        if (weakReference != null) {
            weakReference.clear();
            this.f367937c = null;
        }
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367937c;
        if (weakReference != null) {
            this.f367936b.n(0, (Activity) weakReference.get());
        }
        this.f367935a.h(this.f367938d, this.f367939e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367935a.i();
        this.f367936b.n(1, null);
    }

    public void e(int i16, String str, Activity activity) {
        if ((ex1.a.d() && ex1.a.b()) ? false : true) {
            m2.e("HABBYGE-MALI.FinderDetailMonitor", "FinderDetailMonitor, monitor, dontNeedMonitorFinder true !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.FinderDetailMonitor", "FinderDetailMonitor, monitor: %d, %s", Integer.valueOf(i16), str);
        if (i16 == 0) {
            this.f367937c = new WeakReference(activity);
            hx1.e.a().e(TAVExporter.VIDEO_EXPORT_WIDTH, str);
        } else if (i16 == 1) {
            hx1.e.a().e(721, str);
        } else if (i16 == 2) {
            hx1.e.a().e(722, str);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(723, str);
        }
    }
}
