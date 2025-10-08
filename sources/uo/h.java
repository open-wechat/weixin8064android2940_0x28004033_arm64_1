package uo;

import android.view.View;
import to.j;
import wo.n;
import xo.m;

/* loaded from: classes14.dex */
public class h extends f {
    public n E;
    public boolean F;

    public h(vo.d dVar) {
        super(dVar);
        this.F = false;
    }

    @Override // uo.a
    public int c() {
        return -2147483647;
    }

    @Override // uo.a
    public xo.d g(m mVar) {
        View viewD;
        n nVar = this.E;
        if (nVar != null && (viewD = nVar.d(mVar)) != null) {
            j.f366063p0.post(new g(this, viewD));
        }
        return super.g(mVar);
    }

    @Override // uo.a
    public void i() {
        super.i();
        this.F = false;
    }
}
