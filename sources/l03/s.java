package l03;

/* loaded from: classes12.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f295032d;

    public s(v vVar) {
        this.f295032d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f295032d.f295044c) {
            this.f295032d.a();
        }
    }
}
