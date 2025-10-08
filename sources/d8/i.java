package d8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Format f208757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f208758e;

    public i(m mVar, Format format) {
        this.f208758e = mVar;
        this.f208757d = format;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f208758e.f208768b.A(this.f208757d);
    }
}
