package el1;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.webview.ui.tools.v3;
import com.tencent.mm.plugin.webview.ui.tools.w3;
import kotlin.jvm.internal.o;
import yt.i3;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ d f221967d;

    public b(d dVar) {
        this.f221967d = dVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        View view;
        d dVar = this.f221967d;
        ViewTreeObserver viewTreeObserver = dVar.f221975m;
        if (viewTreeObserver != null) {
            o.d(viewTreeObserver);
            if (!viewTreeObserver.isAlive() && (view = dVar.f221974i) != null) {
                o.d(view);
                dVar.f221975m = view.getViewTreeObserver();
            }
            ViewTreeObserver viewTreeObserver2 = dVar.f221975m;
            o.d(viewTreeObserver2);
            viewTreeObserver2.removeGlobalOnLayoutListener(dVar);
            dVar.f221975m = null;
        }
        if (!dVar.f221976n) {
            dVar.f221970e = null;
        }
        i3 i3Var = dVar.f221978p;
        if (i3Var != null) {
            o.d(i3Var);
            w3 w3Var = ((v3) i3Var).f176769a;
            w3Var.f176823g = null;
            w3Var.c(w3Var.f176822f ? "cancel" : "hide", null);
        }
    }
}
