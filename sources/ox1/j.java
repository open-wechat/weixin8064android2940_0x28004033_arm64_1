package ox1;

import android.view.View;
import java.lang.ref.WeakReference;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class j implements f {
    public void a(View view, pm6 pm6Var) {
        if (pm6Var == null) {
            return;
        }
        if (view != null) {
            l.f323031a.put(pm6Var.f407502d + '|' + pm6Var.f407508m + '|' + pm6Var.f407510o, new WeakReference(view));
        }
        pm6Var.f407511p = System.currentTimeMillis() - pm6Var.f407510o;
        hx1.e.a().e(800, pm6Var);
    }
}
