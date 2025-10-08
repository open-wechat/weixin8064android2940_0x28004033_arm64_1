package d6;

/* loaded from: classes11.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final l f208247d;

    /* renamed from: e */
    public final Runnable f208248e;

    public k(l lVar, Runnable runnable) {
        this.f208247d = lVar;
        this.f208248e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f208247d;
        try {
            this.f208248e.run();
        } finally {
            lVar.a();
        }
    }
}
