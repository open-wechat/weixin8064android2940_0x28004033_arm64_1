package ug3;

import android.content.Context;
import rg0.j1;
import xg3.k0;
import xg3.q0;

@cv4.b
/* loaded from: classes6.dex */
public class s extends bv4.w implements xg3.t {

    /* renamed from: d, reason: collision with root package name */
    public k0 f372907d;

    /* renamed from: e, reason: collision with root package name */
    public q0 f372908e;

    public k0 aa() {
        j1.b().c();
        if (this.f372907d == null) {
            this.f372907d = new k0();
        }
        return this.f372907d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        j1.e().j(new r(this));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        k0 k0Var = this.f372907d;
        if (k0Var != null) {
            k0Var.f();
        }
    }
}
