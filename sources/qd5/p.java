package qd5;

/* loaded from: classes15.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f335772d;

    public p(y yVar) {
        this.f335772d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        nd5.d dVar = this.f335772d.f335804h;
        if (dVar != null) {
            ((g14.g) dVar).f235118a.f235125j = true;
        }
    }
}
