package c53;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class n implements f53.d {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f19677d;

    public n(WeakReference ref) {
        kotlin.jvm.internal.o.g(ref, "ref");
        this.f19677d = ref;
    }

    @Override // f53.d
    public void y(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "view");
        f53.d dVar = (f53.d) this.f19677d.get();
        if (dVar != null) {
            dVar.y(view, i16, i17);
        }
    }

    @Override // f53.d
    public void z(f53.c state) {
        kotlin.jvm.internal.o.g(state, "state");
        f53.d dVar = (f53.d) this.f19677d.get();
        if (dVar != null) {
            dVar.z(state);
        }
    }
}
