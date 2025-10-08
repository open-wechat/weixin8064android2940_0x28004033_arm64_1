package k9;

import android.view.Surface;

/* loaded from: classes13.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f287787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f287788e;

    public q(s sVar, Surface surface) {
        this.f287788e = sVar;
        this.f287787d = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f287788e.f287792b.r(this.f287787d);
    }
}
