package uz1;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f377029d;

    public j(q qVar) {
        this.f377029d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f377029d;
        qVar.E = qVar.f377039d.getBitmap();
        ot4.d.b(new l(qVar), "saveFaceBitmap");
    }
}
