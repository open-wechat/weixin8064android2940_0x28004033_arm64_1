package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class n implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367965c;

    /* renamed from: a, reason: collision with root package name */
    public final d f367963a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367964b = new px1.f(8, "18260", "1008");

    /* renamed from: d, reason: collision with root package name */
    public final l f367966d = new l(this);

    /* renamed from: e, reason: collision with root package name */
    public final m f367967e = new m(this);

    @Override // tx1.p0
    public void a() {
        this.f367964b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367964b.n(2, null);
        WeakReference weakReference = this.f367965c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f367965c = null;
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367965c;
        if (weakReference != null) {
            this.f367964b.n(0, weakReference != null ? (Activity) weakReference.get() : null);
        }
        this.f367963a.h(this.f367966d, this.f367967e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367963a.i();
        this.f367964b.n(1, null);
    }

    public final void e(int i16, String aName, Activity activity) {
        kotlin.jvm.internal.o.g(aName, "aName");
        m2.j("HABBYGE-MALI.FinderFeedRelMonitor", "monitor: %d, %s", Integer.valueOf(i16), aName);
        if (i16 == 0) {
            if (activity != null) {
                this.f367965c = new WeakReference(activity);
            }
            hx1.e.a().e(728, aName);
        } else if (i16 == 1) {
            hx1.e.a().e(729, aName);
        } else if (i16 == 2) {
            hx1.e.a().e(TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_SPACE_NOT_ENOUGH, aName);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(731, aName);
        }
    }
}
