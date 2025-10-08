package o71;

/* loaded from: classes15.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f317033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f317034e;

    public l(x xVar, long j16) {
        this.f317034e = xVar;
        this.f317033d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f317034e;
        if (xVar.J()) {
            xVar.f317049r.seekTo(this.f317033d);
        }
    }
}
