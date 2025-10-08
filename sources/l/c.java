package l;

/* loaded from: classes11.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f294776d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f294777e;

    public c(Runnable runnable, boolean z16) {
        this.f294776d = runnable;
        this.f294777e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f294776d.run();
    }
}
