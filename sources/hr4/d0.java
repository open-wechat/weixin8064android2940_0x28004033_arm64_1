package hr4;

import android.content.Context;

/* loaded from: classes11.dex */
public class d0 extends b0 {

    /* renamed from: r */
    public final long f264583r;

    /* renamed from: s */
    public g0 f264584s;

    /* renamed from: t */
    public j0 f264585t;

    public d0(Context context) {
        super(context);
        this.f264583r = System.currentTimeMillis();
    }

    @Override // hr4.b0
    public int d() {
        j0 j0Var = this.f264585t;
        if (j0Var != null) {
            return j0Var.d();
        }
        g0 g0Var = this.f264584s;
        if (g0Var != null) {
            return g0Var.d();
        }
        return -1;
    }

    public void j() {
        this.f264575m = System.currentTimeMillis();
        synchronized (this) {
            if (this.f264584s == null && this.f264585t == null) {
                c0 c0Var = new c0(this, this);
                this.f264584s = c0Var;
                c0Var.j();
            } else {
                if (this.f264585t == null) {
                    this.f264585t = k();
                }
                j0 j0Var = this.f264585t;
                if (j0Var != null) {
                    j0Var.j(2);
                }
            }
        }
    }

    public final j0 k() {
        b0 b0Var = this.f264584s;
        if (b0Var == null) {
            b0Var = this;
        }
        j0 j0Var = new j0(b0Var);
        h0 h0Var = new h0("signal_acc");
        w wVar = new w(this.f264569d, "signal_acc");
        wVar.e();
        h0Var.f264592b = wVar;
        h0Var.f264591a = wVar.getInt("acc_total", 0);
        j0Var.f264599t = this.f264583r;
        j0Var.f264598s = h0Var;
        return j0Var;
    }
}
