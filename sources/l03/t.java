package l03;

/* loaded from: classes15.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f295033d;

    public t(v vVar) {
        this.f295033d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f295033d.f295044c) {
            this.f295033d.b();
        }
    }
}
