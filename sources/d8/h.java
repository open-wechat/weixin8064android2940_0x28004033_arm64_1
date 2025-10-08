package d8;

/* loaded from: classes15.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f208753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f208754e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f208755f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f208756g;

    public h(m mVar, String str, long j16, long j17) {
        this.f208756g = mVar;
        this.f208753d = str;
        this.f208754e = j16;
        this.f208755f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f208756g.f208768b.d(this.f208753d, this.f208754e, this.f208755f);
    }
}
