package d8;

/* loaded from: classes15.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f208766e;

    public l(m mVar, int i16) {
        this.f208766e = mVar;
        this.f208765d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f208766e.f208768b.q(this.f208765d);
    }
}
