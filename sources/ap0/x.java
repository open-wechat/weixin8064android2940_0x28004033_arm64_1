package ap0;

import androidx.lifecycle.k0;

/* loaded from: classes12.dex */
public final class x implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f8480d;

    public x(a0 a0Var) {
        this.f8480d = a0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        op0.d dVar = (op0.d) obj;
        m mVar = (m) this.f8480d.f65158w;
        if (mVar != null) {
            kotlin.jvm.internal.o.d(dVar);
            mVar.M(dVar);
        }
    }
}
