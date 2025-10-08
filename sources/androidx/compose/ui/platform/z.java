package androidx.compose.ui.platform;

import android.R;

/* loaded from: classes12.dex */
public abstract class z {
    public static final void a(h4.l info, u2.x semanticsNode) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(semanticsNode, "semanticsNode");
        if (h0.a(semanticsNode)) {
            u2.n0 n0Var = u2.j.f369051a;
            u2.a aVar = (u2.a) u2.l.a(semanticsNode.f369101e, u2.j.f369056f);
            if (aVar != null) {
                info.b(new h4.f(R.id.accessibilityActionSetProgress, aVar.f368995a));
            }
        }
    }
}
