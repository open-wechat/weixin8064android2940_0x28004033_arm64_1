package x94;

/* loaded from: classes14.dex */
public class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f421692d;

    /* renamed from: e */
    public final /* synthetic */ j0 f421693e;

    public i0(j0 j0Var, int i16) {
        this.f421693e = j0Var;
        this.f421692d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var = this.f421693e.f421697d;
        h94.w wVar = k0Var.f421707b;
        if (wVar != null) {
            wVar.G(this.f421692d, k0Var.f421708c);
        }
    }
}
