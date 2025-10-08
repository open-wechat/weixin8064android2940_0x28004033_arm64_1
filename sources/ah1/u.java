package ah1;

/* loaded from: classes11.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3497f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3498g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3499h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3500i;

    public u(String str, v vVar, long j16, long j17, String str2, long j18) {
        this.f3495d = str;
        this.f3496e = vVar;
        this.f3497f = j16;
        this.f3498g = j17;
        this.f3499h = str2;
        this.f3500i = j18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v55.i1.a("UploadFileAsync", new t(this.f3495d, this.f3496e, this.f3497f, this.f3498g, this.f3499h, this.f3500i));
    }
}
