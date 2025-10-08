package cd3;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f23068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean[] f23069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f23070f;

    public h(u uVar, Throwable th6, boolean[] zArr) {
        this.f23070f = uVar;
        this.f23068d = th6;
        this.f23069e = zArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23070f.f(this.f23068d);
        synchronized (this.f23069e) {
            boolean[] zArr = this.f23069e;
            zArr[0] = true;
            zArr.notifyAll();
        }
    }
}
