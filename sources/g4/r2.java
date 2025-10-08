package g4;

import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class r2 extends q2 {

    /* renamed from: n, reason: collision with root package name */
    public x3.d f235941n;

    /* renamed from: o, reason: collision with root package name */
    public x3.d f235942o;

    /* renamed from: p, reason: collision with root package name */
    public x3.d f235943p;

    public r2(v2 v2Var, WindowInsets windowInsets) {
        super(v2Var, windowInsets);
        this.f235941n = null;
        this.f235942o = null;
        this.f235943p = null;
    }

    @Override // g4.t2
    public x3.d i() {
        if (this.f235942o == null) {
            this.f235942o = x3.d.b(this.f235929c.getMandatorySystemGestureInsets());
        }
        return this.f235942o;
    }

    @Override // g4.t2
    public x3.d k() {
        if (this.f235941n == null) {
            this.f235941n = x3.d.b(this.f235929c.getSystemGestureInsets());
        }
        return this.f235941n;
    }

    @Override // g4.t2
    public x3.d m() {
        if (this.f235943p == null) {
            this.f235943p = x3.d.b(this.f235929c.getTappableElementInsets());
        }
        return this.f235943p;
    }

    @Override // g4.p2, g4.t2
    public void t(x3.d dVar) {
    }

    public r2(v2 v2Var, r2 r2Var) {
        super(v2Var, r2Var);
        this.f235941n = null;
        this.f235942o = null;
        this.f235943p = null;
    }
}
