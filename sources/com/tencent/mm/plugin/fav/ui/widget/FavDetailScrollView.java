package com.tencent.mm.plugin.fav.ui.widget;

import a12.e;
import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.fav.ui.detail.b;
import com.tencent.mm.ui.widget.MMLoadScrollView;

/* loaded from: classes13.dex */
public class FavDetailScrollView extends MMLoadScrollView {

    /* renamed from: e */
    public e f95863e;

    public FavDetailScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        e eVar;
        super.onScrollChanged(i16, i17, i18, i19);
        if (getScrollY() == 0 && (eVar = this.f95863e) != null) {
            ((b) eVar).f95099a.hideActionbarLine();
            return;
        }
        e eVar2 = this.f95863e;
        if (eVar2 != null) {
            ((b) eVar2).f95099a.showActionbarLine();
        }
    }

    public void setOnScrollChangeListener(e eVar) {
        this.f95863e = eVar;
    }

    public FavDetailScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
