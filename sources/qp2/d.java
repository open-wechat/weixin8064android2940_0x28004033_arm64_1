package qp2;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f338738d;

    public d(f fVar) {
        this.f338738d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f338738d;
        s sVar = fVar.f338742b;
        if (sVar != null) {
            sVar.a();
        }
        s sVar2 = fVar.f338742b;
        if (sVar2 != null) {
            sVar2.b();
        }
    }
}
