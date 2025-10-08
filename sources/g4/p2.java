package g4;

import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class p2 extends o2 {

    /* renamed from: m, reason: collision with root package name */
    public x3.d f235938m;

    public p2(v2 v2Var, WindowInsets windowInsets) {
        super(v2Var, windowInsets);
        this.f235938m = null;
    }

    @Override // g4.t2
    public v2 b() {
        return v2.h(this.f235929c.consumeStableInsets(), null);
    }

    @Override // g4.t2
    public v2 c() {
        return v2.h(this.f235929c.consumeSystemWindowInsets(), null);
    }

    @Override // g4.t2
    public final x3.d j() {
        if (this.f235938m == null) {
            WindowInsets windowInsets = this.f235929c;
            this.f235938m = x3.d.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f235938m;
    }

    @Override // g4.t2
    public boolean n() {
        return this.f235929c.isConsumed();
    }

    @Override // g4.t2
    public void t(x3.d dVar) {
        this.f235938m = dVar;
    }

    public p2(v2 v2Var, p2 p2Var) {
        super(v2Var, p2Var);
        this.f235938m = null;
        this.f235938m = p2Var.f235938m;
    }
}
