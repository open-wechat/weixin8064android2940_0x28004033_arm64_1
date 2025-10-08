package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* loaded from: classes7.dex */
public class LoadMoreScrollView extends ScrollView {
    public LoadMoreScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onOverScrolled(int i16, int i17, boolean z16, boolean z17) {
        getScrollY();
        super.onOverScrolled(i16, i17, z16, z17);
    }

    public void setOnLoadMoreListener(d dVar) {
    }

    public LoadMoreScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
