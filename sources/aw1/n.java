package aw1;

import rg0.j1;
import yv1.l0;
import yv1.w0;

/* loaded from: classes10.dex */
public class n extends l0 {

    /* renamed from: e */
    public final c f10073e;

    /* renamed from: f */
    public boolean f10074f = false;

    /* renamed from: g */
    public final Runnable f10075g = new l(this);

    public n(c cVar) {
        this.f10073e = null;
        nh5.a.d(null, cVar);
        this.f10073e = cVar;
    }

    @Override // yv1.m0
    public void Te(long j16, int i16, int i17, String str, w0 w0Var) {
        if (this.f10074f) {
            return;
        }
        j1.e().d().removeCallbacks(this.f10075g);
        j1.e().d().post(new m(this, j16, i16, i17, str, w0Var));
    }
}
