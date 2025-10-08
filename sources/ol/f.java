package ol;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f320401d;

    public f(g gVar) {
        this.f320401d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f320401d.f320402a.f320409d) {
            i.a(this.f320401d.f320402a);
        }
    }
}
