package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View panelIndicator, View headerLine, View headerArrow, float f16, int i16, int i17) {
        kotlin.jvm.internal.o.g(panelIndicator, "panelIndicator");
        kotlin.jvm.internal.o.g(headerLine, "headerLine");
        kotlin.jvm.internal.o.g(headerArrow, "headerArrow");
        if (f16 < 0.0f) {
            float fMin = ((Integer.min(Math.max(0, i16 - 44), 44) * 1.0f) / 44) * 1.0f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(fMin));
            Collections.reverse(arrayList);
            ie0.a.d(headerLine, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/halfscreen/AppBrandHalfScreenPanelHeadIndicatorHolder$Companion", "updatePanelHead", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;FII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            headerLine.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(headerLine, "com/tencent/mm/plugin/appbrand/widget/halfscreen/AppBrandHalfScreenPanelHeadIndicatorHolder$Companion", "updatePanelHead", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;FII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            panelIndicator.getLayoutParams().height = (int) (i17 + (Math.max(0, oj.p(panelIndicator.getContext()) - i17) * (1 - fMin)));
            panelIndicator.requestLayout();
            return;
        }
        float fIntValue = f16 / ((Number) ((oh5.n) k.f85936f).getValue()).intValue();
        float f17 = (fIntValue - 0.5f) * 2.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        float f18 = fIntValue <= 1.0f ? fIntValue : 1.0f;
        float f19 = 0.0f < f18 ? f18 : 0.0f;
        ViewGroup.LayoutParams layoutParams = headerLine.getLayoutParams();
        if (layoutParams != null) {
            j jVar = k.f85935e;
            oh5.g gVar = k.f85938h;
            layoutParams.height = (int) (((Number) ((oh5.n) gVar).getValue()).intValue() + (f19 * (((Number) ((oh5.n) k.f85937g).getValue()).intValue() - ((Number) ((oh5.n) gVar).getValue()).intValue())));
        } else {
            layoutParams = null;
        }
        headerLine.setLayoutParams(layoutParams);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(headerArrow, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/halfscreen/AppBrandHalfScreenPanelHeadIndicatorHolder$Companion", "updatePanelHead", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;FII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        headerArrow.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(headerArrow, "com/tencent/mm/plugin/appbrand/widget/halfscreen/AppBrandHalfScreenPanelHeadIndicatorHolder$Companion", "updatePanelHead", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;FII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
