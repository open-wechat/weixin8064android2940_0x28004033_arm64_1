package g11;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f235057d;

    public k(q qVar) {
        this.f235057d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f235057d;
        qVar.setVisibility(0);
        qVar.bringToFront();
    }
}
