package tc1;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k0 f363490d;

    /* renamed from: e */
    public final /* synthetic */ y0 f363491e;

    public c0(k0 k0Var, y0 y0Var) {
        this.f363490d = k0Var;
        this.f363491e = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var = this.f363490d.f363521f;
        b0 b0Var = new b0(this.f363491e);
        i0Var.getClass();
        if (i0Var.f363514a) {
            return;
        }
        int iIntValue = ((Number) b0Var.invoke()).intValue();
        g gVar = (g) i0Var.f363515b;
        gVar.f363506a.f(new f(gVar.f363507b, iIntValue));
        i0Var.f363514a = true;
    }
}
