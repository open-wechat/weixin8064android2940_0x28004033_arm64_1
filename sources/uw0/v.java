package uw0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public final class v {
    public v(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, View dialogRootView) {
        kotlin.jvm.internal.o.g(dialogRootView, "dialogRootView");
        Context context = dialogRootView.getContext();
        if (i16 == 1 || i16 == 3) {
            ViewGroup.LayoutParams layoutParams = dialogRootView.getLayoutParams();
            kotlin.jvm.internal.o.d(context);
            layoutParams.width = fi5.d.b(context.getResources().getDisplayMetrics().density * 375);
            dialogRootView.setLayoutParams(layoutParams);
            return;
        }
        kotlin.jvm.internal.o.d(context);
        if (!((context.getResources().getConfiguration().screenLayout & 15) >= 3)) {
            ViewGroup.LayoutParams layoutParams2 = dialogRootView.getLayoutParams();
            layoutParams2.width = -1;
            dialogRootView.setLayoutParams(layoutParams2);
        } else {
            u uVar = new u(dialogRootView, context);
            if (dialogRootView.getViewTreeObserver().isAlive()) {
                dialogRootView.getViewTreeObserver().addOnPreDrawListener(new x(dialogRootView, uVar));
            }
        }
    }
}
