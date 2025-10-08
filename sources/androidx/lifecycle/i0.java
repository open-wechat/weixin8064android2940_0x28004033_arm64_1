package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class i0 extends j0 {
    private n0.h mSources = new n0.h();

    public void addSource(g0 g0Var, k0 k0Var) {
        h0 h0Var = new h0(g0Var, k0Var);
        h0 h0Var2 = (h0) this.mSources.e(g0Var, h0Var);
        if (h0Var2 != null && h0Var2.f7303e != k0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (h0Var2 == null && hasActiveObservers()) {
            g0Var.observeForever(h0Var);
        }
    }

    @Override // androidx.lifecycle.g0
    public void onActive() {
        Iterator it = this.mSources.iterator();
        while (true) {
            n0.f fVar = (n0.f) it;
            if (!fVar.hasNext()) {
                return;
            }
            h0 h0Var = (h0) ((Map.Entry) fVar.next()).getValue();
            h0Var.f7302d.observeForever(h0Var);
        }
    }

    @Override // androidx.lifecycle.g0
    public void onInactive() {
        Iterator it = this.mSources.iterator();
        while (true) {
            n0.f fVar = (n0.f) it;
            if (!fVar.hasNext()) {
                return;
            }
            h0 h0Var = (h0) ((Map.Entry) fVar.next()).getValue();
            h0Var.f7302d.removeObserver(h0Var);
        }
    }

    public <S> void removeSource(g0 g0Var) {
        h0 h0Var = (h0) this.mSources.g(g0Var);
        if (h0Var != null) {
            h0Var.f7302d.removeObserver(h0Var);
        }
    }
}
