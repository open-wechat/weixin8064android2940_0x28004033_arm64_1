package androidx.compose.ui.platform;

/* loaded from: classes8.dex */
public abstract class o4 {
    public static final di5.a a(final AbstractComposeView abstractComposeView, androidx.lifecycle.o oVar) {
        if (oVar.b().compareTo(androidx.lifecycle.n.DESTROYED) > 0) {
            androidx.lifecycle.v vVar = new androidx.lifecycle.v() { // from class: androidx.compose.ui.platform.o4$$a
                @Override // androidx.lifecycle.v
                public final void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m event) {
                    AbstractComposeView view = abstractComposeView;
                    kotlin.jvm.internal.o.g(view, "$view");
                    kotlin.jvm.internal.o.g(yVar, "<anonymous parameter 0>");
                    kotlin.jvm.internal.o.g(event, "event");
                    if (event == androidx.lifecycle.m.ON_DESTROY) {
                        view.d();
                    }
                }
            };
            oVar.a(vVar);
            return new p4(oVar, vVar);
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + oVar + "is already destroyed").toString());
    }
}
