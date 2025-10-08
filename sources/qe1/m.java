package qe1;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f336038d;

    public m(t tVar) {
        this.f336038d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f336038d;
        tVar.setVisibility(8);
        if (tVar.getParent() instanceof q) {
            ((q) tVar.getParent()).getClass();
        }
    }
}
