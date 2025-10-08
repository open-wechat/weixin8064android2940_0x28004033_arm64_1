package com.tencent.mm.plugin.story.api;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public abstract class AbsStoryHeaderTipView extends RelativeLayout {
    public AbsStoryHeaderTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void setSnsType(int i16);

    public AbsStoryHeaderTipView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
