package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public abstract class z {
    public static final boolean a(q qVar) {
        if (qVar == null) {
            return false;
        }
        p f65123e = qVar.getF65123e();
        return f65123e == p.f65162f || f65123e == p.f65163g || f65123e == p.f65164h || f65123e == p.f65165i;
    }

    public static final void b(BaseComposingPanel baseComposingPanel, View view, Integer num) {
        kotlin.jvm.internal.o.g(baseComposingPanel, "<this>");
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        int navigationBarHeight = baseComposingPanel.getNavigationBarHeight();
        int dimensionPixelSize = js4.m.a(baseComposingPanel.getContext()).getDimensionPixelSize(R.dimen.ajd);
        int dimensionPixelSize2 = js4.m.a(baseComposingPanel.getContext()).getDimensionPixelSize(R.dimen.ala);
        marginLayoutParams.topMargin = 0;
        if (num != null) {
            dimensionPixelSize2 = baseComposingPanel.getNavigationBarHeight() + num.intValue();
        } else if (navigationBarHeight != 0) {
            dimensionPixelSize2 = (int) (((baseComposingPanel.getNavigationBarHeight() * 1.0f) * (dimensionPixelSize2 + dimensionPixelSize)) / dimensionPixelSize);
        }
        marginLayoutParams.bottomMargin = dimensionPixelSize2;
    }
}
