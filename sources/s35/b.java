package s35;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f351688d;

    public b(h hVar) {
        this.f351688d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f351688d;
        if (!hVar.f351707o) {
            hVar.D();
            return;
        }
        m mVar = hVar.f351700e;
        if (mVar != null) {
            mVar.f(hVar);
            hVar.f351700e = null;
        }
        hVar.f351701f = null;
        hVar.f351708p = true;
    }
}
