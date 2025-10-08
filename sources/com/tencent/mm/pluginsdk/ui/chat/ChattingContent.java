package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class ChattingContent extends FrameLayout {
    public ChattingContent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        View.MeasureSpec.getSize(i16);
        View.MeasureSpec.getSize(i17);
        super.onMeasure(i16, i17);
    }

    public ChattingContent(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
