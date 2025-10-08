package h71;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f259578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f259579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f71.k f259580f;

    public m(r rVar, String str, long j16, f71.k kVar) {
        this.f259578d = str;
        this.f259579e = j16;
        this.f259580f = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jD;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jD = j71.g.d(this.f259578d);
        } catch (OutOfMemoryError unused) {
            j71.g.p(5, "VideoProxy", "initCache, calculate cacheSize OOM usedSpace set to 0", null);
            jD = 0;
        }
        long jMin = Math.min(this.f259579e + jD, e71.a.a().f219501j);
        this.f259580f.f226206d = jMin;
        j71.g.p(4, "VideoProxy", "initCache, update cacheSize=" + jMin + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }
}
