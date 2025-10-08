package k9;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f287779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f287780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f287781f;

    public o(s sVar, int i16, long j16) {
        this.f287781f = sVar;
        this.f287779d = i16;
        this.f287780e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f287781f.f287792b.h(this.f287779d, this.f287780e);
    }
}
