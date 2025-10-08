package d8;

/* loaded from: classes15.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f208760e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f208761f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f208762g;

    public j(m mVar, int i16, long j16, long j17) {
        this.f208762g = mVar;
        this.f208759d = i16;
        this.f208760e = j16;
        this.f208761f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f208762g.f208768b.v(this.f208759d, this.f208760e, this.f208761f);
    }
}
