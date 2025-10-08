package bv4;

/* loaded from: classes11.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f18380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f18381e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f18382f;

    public i0(w wVar, Throwable th6, boolean z16) {
        this.f18380d = wVar;
        this.f18381e = th6;
        this.f18382f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18380d.setLastCallerStack(this.f18381e);
        n0.j(null, this.f18380d, r.INITIALIZED, this.f18382f, true, false);
    }
}
