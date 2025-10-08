package tb4;

/* loaded from: classes10.dex */
public final class k3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p3 f363168d;

    /* renamed from: e */
    public final /* synthetic */ String f363169e;

    public k3(p3 p3Var, String str) {
        this.f363168d = p3Var;
        this.f363169e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p3 p3Var = this.f363168d;
        p3Var.f363259h = tw4.e1.P(p3Var.f363258g, "", this.f363169e, true, false, null);
    }
}
