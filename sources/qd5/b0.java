package qd5;

/* loaded from: classes15.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f335702d;

    public b0(j0 j0Var) {
        this.f335702d = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z00.o oVar;
        kd5.d dVar = this.f335702d.f335743i;
        if (dVar == null || (oVar = ((e14.k) dVar).f217725a) == null) {
            return;
        }
        oVar.b();
    }
}
