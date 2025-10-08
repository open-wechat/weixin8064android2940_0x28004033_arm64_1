package rg2;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class y implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f345853d;

    public y(WeakReference weakReference) {
        kotlin.jvm.internal.o.g(weakReference, "weakReference");
        this.f345853d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z1 z1Var = (z1) this.f345853d.get();
        if (z1Var != null) {
            kotlinx.coroutines.l.d(z1Var.f345871e, null, null, new x(zBooleanValue, z1Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
