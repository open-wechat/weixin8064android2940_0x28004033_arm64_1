package k9;

import com.google.android.exoplayer2.Format;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Format f287777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f287778e;

    public n(s sVar, Format format) {
        this.f287778e = sVar;
        this.f287777d = format;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f287778e.f287792b.t(this.f287777d);
    }
}
