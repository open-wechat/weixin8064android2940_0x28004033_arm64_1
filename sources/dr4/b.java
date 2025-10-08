package dr4;

/* loaded from: classes4.dex */
public class b implements Runnable {
    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        try {
            Thread.sleep(60000L);
        } catch (InterruptedException unused) {
        }
    }
}
