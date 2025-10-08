package go3;

/* loaded from: classes9.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f255021d;

    public q(p pVar) {
        this.f255021d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        wn3.h hVar = this.f255021d.f254999v;
        if (hVar != null) {
            hVar.a(3, null);
        }
    }
}
