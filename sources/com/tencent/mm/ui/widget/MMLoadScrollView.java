package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import y45.j1;

/* loaded from: classes13.dex */
public class MMLoadScrollView extends ScrollView {

    /* renamed from: d */
    public j1 f197929d;

    public MMLoadScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onOverScrolled(int i16, int i17, boolean z16, boolean z17) {
        j1 j1Var;
        if (z17 && i17 > 0 && (j1Var = this.f197929d) != null) {
            ((com.tencent.mm.plugin.fav.ui.detail.a) j1Var).f95095a.f95016h.f387323q = true;
        }
        super.onOverScrolled(i16, i17, z16, z17);
    }

    public void setOnTopOrBottomListerner(j1 j1Var) {
        this.f197929d = j1Var;
    }

    public MMLoadScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
