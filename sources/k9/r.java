package k9;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8.f f287789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f287790e;

    public r(s sVar, e8.f fVar) {
        this.f287790e = sVar;
        this.f287789d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f287789d) {
        }
        this.f287790e.f287792b.j(this.f287789d);
    }
}
