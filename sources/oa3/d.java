package oa3;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes9.dex */
public final class d implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ e f317515d;

    public d(e eVar) {
        this.f317515d = eVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        e eVar = this.f317515d;
        ViewTreeObserver viewTreeObserver = eVar.f317522m;
        if (viewTreeObserver != null) {
            kotlin.jvm.internal.o.d(viewTreeObserver);
            if (!viewTreeObserver.isAlive()) {
                View view = eVar.f317521i;
                kotlin.jvm.internal.o.d(view);
                eVar.f317522m = view.getViewTreeObserver();
            }
            ViewTreeObserver viewTreeObserver2 = eVar.f317522m;
            kotlin.jvm.internal.o.d(viewTreeObserver2);
            viewTreeObserver2.removeGlobalOnLayoutListener(eVar);
            eVar.f317522m = null;
        }
        eVar.getClass();
        eVar.getClass();
    }
}
