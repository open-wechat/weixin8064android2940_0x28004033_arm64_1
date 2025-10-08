package wk2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l4 {
    public l4(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View headerLine, View headerArrow, int i16, float f16) {
        kotlin.jvm.internal.o.g(headerLine, "headerLine");
        kotlin.jvm.internal.o.g(headerArrow, "headerArrow");
        md2.k4.f304092a.M2("ShoppingPanelHeadIndicatorHolder", "updatePanelHead " + f16 + ",panelPosY:" + i16);
        float fIntValue = f16 / ((float) ((Number) ((oh5.n) m4.f392979e).getValue()).intValue());
        float f17 = (fIntValue - 0.5f) * 2.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (fIntValue > 1.0f) {
            fIntValue = 1.0f;
        }
        float f18 = 0.0f < fIntValue ? fIntValue : 0.0f;
        ViewGroup.LayoutParams layoutParams = headerLine.getLayoutParams();
        if (layoutParams != null) {
            l4 l4Var = m4.f392978d;
            oh5.g gVar = m4.f392981g;
            layoutParams.height = (int) (((Number) ((oh5.n) gVar).getValue()).intValue() + (f18 * (((Number) ((oh5.n) m4.f392980f).getValue()).intValue() - ((Number) ((oh5.n) gVar).getValue()).intValue())));
        } else {
            layoutParams = null;
        }
        headerLine.setLayoutParams(layoutParams);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(headerArrow, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeadIndicatorHolder$Companion", "updatePanelHead", "(Landroid/view/View;Landroid/view/View;IF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        headerArrow.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(headerArrow, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeadIndicatorHolder$Companion", "updatePanelHead", "(Landroid/view/View;Landroid/view/View;IF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
