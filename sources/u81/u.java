package u81;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public final class u implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ w f371411d;

    public u(w wVar) {
        this.f371411d = wVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        w wVar = this.f371411d;
        ViewTreeObserver viewTreeObserver = wVar.f371427s;
        if (viewTreeObserver != null) {
            kotlin.jvm.internal.o.d(viewTreeObserver);
            if (!viewTreeObserver.isAlive()) {
                View view = wVar.f371426r;
                kotlin.jvm.internal.o.d(view);
                wVar.f371427s = view.getViewTreeObserver();
            }
            ViewTreeObserver viewTreeObserver2 = wVar.f371427s;
            kotlin.jvm.internal.o.d(viewTreeObserver2);
            viewTreeObserver2.removeGlobalOnLayoutListener(wVar);
            wVar.f371427s = null;
        }
        wVar.f371431w.invoke(Integer.valueOf(wVar.f371416e.f371373e.size() + wVar.f371416e.f371372d.size()));
    }
}
