package cv;

/* loaded from: classes12.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f206246d;

    public j1(long j16) {
        this.f206246d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f206246d != l1.f206259d) {
            return;
        }
        l1.f206260e = true;
        l1.f206256a.b("Timer");
    }
}
