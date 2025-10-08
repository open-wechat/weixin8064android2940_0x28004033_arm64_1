package r1;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import j1.z1;

/* loaded from: classes12.dex */
public final class b implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f341364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f341365b;

    public b(g0 g0Var, k0 k0Var) {
        this.f341364a = g0Var;
        this.f341365b = k0Var;
    }

    @Override // j1.z1
    public void dispose() {
        this.f341364a.removeObserver(this.f341365b);
    }
}
