package tx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class k implements p0 {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367951c;

    /* renamed from: a, reason: collision with root package name */
    public final d f367949a = new d();

    /* renamed from: b, reason: collision with root package name */
    public final px1.f f367950b = new px1.f(9, "18260", "1009");

    /* renamed from: d, reason: collision with root package name */
    public final i f367952d = new i(this);

    /* renamed from: e, reason: collision with root package name */
    public final j f367953e = new j(this);

    @Override // tx1.p0
    public void a() {
        this.f367950b.n(3, null);
    }

    @Override // tx1.p0
    public void b() {
        this.f367950b.n(2, null);
        WeakReference weakReference = this.f367951c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f367951c = null;
    }

    @Override // tx1.p0
    public void c() {
        WeakReference weakReference = this.f367951c;
        if (weakReference != null) {
            this.f367950b.n(0, weakReference != null ? (Activity) weakReference.get() : null);
        }
        this.f367949a.h(this.f367952d, this.f367953e);
    }

    @Override // tx1.p0
    public void d() {
        this.f367949a.i();
        this.f367950b.n(1, null);
    }

    public final void e(int i16, String aName, Activity activity) {
        kotlin.jvm.internal.o.g(aName, "aName");
        m2.j("HABBYGE-MALI.FinderFavMonitor", "monitor: %d, %s", Integer.valueOf(i16), aName);
        if (i16 == 0) {
            if (activity != null) {
                this.f367951c = new WeakReference(activity);
            }
            hx1.e.a().e(TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION, aName);
        } else if (i16 == 1) {
            hx1.e.a().e(733, aName);
        } else if (i16 == 2) {
            hx1.e.a().e(v81.a.CTRL_INDEX, aName);
        } else {
            if (i16 != 3) {
                return;
            }
            hx1.e.a().e(v81.b.CTRL_INDEX, aName);
        }
    }
}
