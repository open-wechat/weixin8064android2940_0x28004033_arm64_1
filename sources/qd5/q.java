package qd5;

/* loaded from: classes15.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f335775d;

    public q(y yVar) {
        this.f335775d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        nd5.d dVar = this.f335775d.f335804h;
        if (dVar != null) {
            ((g14.g) dVar).f235118a.f235125j = true;
        }
    }
}
