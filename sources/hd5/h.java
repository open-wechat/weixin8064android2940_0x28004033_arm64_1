package hd5;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f260714d;

    public h(j jVar) {
        this.f260714d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f260714d;
        jVar.getClass();
        if (!j.f260718o) {
            jVar.getClass();
            gd5.h.c("Soter.SoterCoreTreble", "soter: retryFunc stop, canRetry:%b isInitializeSuccessed:%b", Boolean.TRUE, Boolean.valueOf(j.f260718o));
            return;
        }
        int i16 = jVar.f260724d + 1;
        jVar.f260724d = i16;
        if (j.f260716m == 2) {
            gd5.h.c("Soter.SoterCoreTreble", "soter: retryFunc stop, CONNECTED", new Object[0]);
        } else {
            gd5.h.c("Soter.SoterCoreTreble", "soter: retryFunc bindservice no response: %d delay: %d", Integer.valueOf(i16), Long.valueOf(j.y(jVar.f260724d)));
            jVar.v(true);
        }
    }
}
