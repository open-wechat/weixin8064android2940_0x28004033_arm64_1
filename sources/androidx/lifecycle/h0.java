package androidx.lifecycle;

/* loaded from: classes11.dex */
public class h0 implements k0 {

    /* renamed from: d */
    public final g0 f7302d;

    /* renamed from: e */
    public final k0 f7303e;

    /* renamed from: f */
    public int f7304f = -1;

    public h0(g0 g0Var, k0 k0Var) {
        this.f7302d = g0Var;
        this.f7303e = k0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = this.f7304f;
        g0 g0Var = this.f7302d;
        if (i16 != g0Var.getVersion()) {
            this.f7304f = g0Var.getVersion();
            this.f7303e.onChanged(obj);
        }
    }
}
