package l3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* loaded from: classes12.dex */
public class e0 implements c0 {
    @Override // l3.c0
    public void a(View composeView, int i16, int i17) {
        kotlin.jvm.internal.o.g(composeView, "composeView");
    }

    public void b(WindowManager windowManager, View popupView, ViewGroup.LayoutParams params) {
        kotlin.jvm.internal.o.g(windowManager, "windowManager");
        kotlin.jvm.internal.o.g(popupView, "popupView");
        kotlin.jvm.internal.o.g(params, "params");
        windowManager.updateViewLayout(popupView, params);
    }
}
