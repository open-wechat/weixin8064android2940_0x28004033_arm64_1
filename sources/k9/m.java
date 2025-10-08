package k9;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f287773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f287774e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f287775f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f287776g;

    public m(s sVar, String str, long j16, long j17) {
        this.f287776g = sVar;
        this.f287773d = str;
        this.f287774e = j16;
        this.f287775f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f287776g.f287792b.p(this.f287773d, this.f287774e, this.f287775f);
    }
}
