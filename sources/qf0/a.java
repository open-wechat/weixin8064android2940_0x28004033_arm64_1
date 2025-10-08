package qf0;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f336405d;

    public a(b bVar) {
        this.f336405d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f336405d.f336406d) {
            mg0.c cVar = this.f336405d.f336406d.f336417a;
            if (cVar != null) {
                cVar.d();
                this.f336405d.f336406d.f336417a = null;
            }
        }
    }
}
