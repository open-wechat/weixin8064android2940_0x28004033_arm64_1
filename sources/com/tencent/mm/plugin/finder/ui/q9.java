package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class q9 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ FinderModifyNameUI f122000d;

    public q9(FinderModifyNameUI finderModifyNameUI) {
        this.f122000d = finderModifyNameUI;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) throws Resources.NotFoundException {
        if (i29 != i19) {
            FinderModifyNameUI finderModifyNameUI = this.f122000d;
            int dimensionPixelSize = finderModifyNameUI.getResources().getDimensionPixelSize(R.dimen.dv);
            if (i29 < i19) {
                View view2 = finderModifyNameUI.f120971v;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("inputContainer");
                    throw null;
                }
                if (view2.getHeight() < dimensionPixelSize) {
                    View view3 = finderModifyNameUI.f120971v;
                    if (view3 != null) {
                        view3.scrollBy(0, i19 - i29);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("inputContainer");
                        throw null;
                    }
                }
                return;
            }
            View view4 = finderModifyNameUI.f120971v;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("inputContainer");
                throw null;
            }
            if (view4.getScrollY() > 0) {
                View view5 = finderModifyNameUI.f120971v;
                if (view5 != null) {
                    view5.scrollBy(0, i19 - i29);
                } else {
                    kotlin.jvm.internal.o.o("inputContainer");
                    throw null;
                }
            }
        }
    }
}
