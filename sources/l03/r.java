package l03;

/* loaded from: classes12.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f295031d;

    public r(v vVar) {
        this.f295031d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f295031d.f295044c) {
            v.d(this.f295031d);
        }
    }
}
