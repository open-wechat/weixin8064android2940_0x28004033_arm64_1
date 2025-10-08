package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class BasePanelKeybordLayout extends KeyboardLinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public int f185010m;

    public BasePanelKeybordLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185010m = -1;
    }

    public abstract List<View> getPanelView();

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        List<View> panelView;
        View next;
        ViewGroup.LayoutParams layoutParams;
        View.MeasureSpec.getSize(i16);
        int size = View.MeasureSpec.getSize(i17);
        if (size >= 0) {
            int i18 = this.f185010m;
            if (i18 < 0) {
                this.f185010m = size;
            } else {
                int i19 = i18 - size;
                this.f185010m = size;
                if (i19 != 0 && (panelView = getPanelView()) != null) {
                    Iterator<View> it = panelView.iterator();
                    while (it.hasNext() && (layoutParams = (next = it.next()).getLayoutParams()) != null) {
                        int i26 = layoutParams.height;
                        int i27 = i26 < 0 ? 0 : i26 - i19;
                        if (i27 < 0) {
                            i27 = 0;
                        }
                        int iB = com.tencent.mm.sdk.platformtools.d2.b(com.tencent.mm.sdk.platformtools.a3.f181960a, true);
                        int iG = com.tencent.mm.sdk.platformtools.d2.g(getContext());
                        int i28 = com.tencent.mm.sdk.platformtools.d2.f182023b;
                        if (i28 > 0 && size >= i28) {
                            i27 = iG;
                        }
                        int i29 = (i27 <= 0 || i27 >= iB || next.getVisibility() == 0) ? i27 : 0;
                        if (i29 > iG) {
                            i29 = iG;
                        }
                        if (i29 <= 0 || i29 >= iG) {
                            iG = i29;
                        }
                        layoutParams.height = iG;
                        next.setLayoutParams(layoutParams);
                    }
                }
            }
        }
        super.onMeasure(i16, i17);
    }

    public void setOnMeasureListener(w1 w1Var) {
    }

    public BasePanelKeybordLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185010m = -1;
    }
}
