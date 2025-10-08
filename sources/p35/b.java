package p35;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f324103d;

    public b(h hVar) {
        this.f324103d = hVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        h hVar = this.f324103d;
        hVar.t();
        ViewTreeObserver viewTreeObserver = hVar.f324122q2;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                View view = hVar.f324121p2;
                hVar.f324122q2 = view != null ? view.getViewTreeObserver() : null;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(hVar);
        }
        hVar.f324122q2 = null;
        i iVar = hVar.f324113h2;
        if (iVar != null) {
            com.tencent.mm.ui.widget.dialog.d.b(iVar);
        } else {
            o.o("containerDialog");
            throw null;
        }
    }
}
