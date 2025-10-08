package e8;

/* loaded from: classes14.dex */
public class i extends Thread {

    /* renamed from: d */
    public final /* synthetic */ j f219621d;

    public i(j jVar) {
        this.f219621d = jVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        j jVar = this.f219621d;
        jVar.getClass();
        do {
            try {
            } catch (InterruptedException e16) {
                throw new IllegalStateException(e16);
            }
        } while (jVar.d());
    }
}
