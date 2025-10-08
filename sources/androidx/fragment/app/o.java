package androidx.fragment.app;

import android.transition.Transition;

/* loaded from: classes12.dex */
public class o extends n {

    /* renamed from: c, reason: collision with root package name */
    public final Object f7100c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7101d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f7102e;

    public o(m3 m3Var, c4.h hVar, boolean z16, boolean z17) {
        super(m3Var, hVar);
        l3 l3Var = m3Var.f7075a;
        l3 l3Var2 = l3.VISIBLE;
        Fragment fragment = m3Var.f7077c;
        if (l3Var == l3Var2) {
            this.f7100c = z16 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            this.f7101d = z16 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap();
        } else {
            this.f7100c = z16 ? fragment.getReturnTransition() : fragment.getExitTransition();
            this.f7101d = true;
        }
        if (!z17) {
            this.f7102e = null;
        } else if (z16) {
            this.f7102e = fragment.getSharedElementReturnTransition();
        } else {
            this.f7102e = fragment.getSharedElementEnterTransition();
        }
    }

    public final b3 c(Object obj) {
        if (obj == null) {
            return null;
        }
        b3 b3Var = r2.f7143b;
        if (obj instanceof Transition) {
            return b3Var;
        }
        b3 b3Var2 = r2.f7144c;
        if (b3Var2 != null && b3Var2.e(obj)) {
            return b3Var2;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f7082a.f7077c + " is not a valid framework Transition or AndroidX Transition");
    }
}
