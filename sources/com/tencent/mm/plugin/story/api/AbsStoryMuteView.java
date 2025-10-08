package com.tencent.mm.plugin.story.api;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public abstract class AbsStoryMuteView extends RelativeLayout {
    public AbsStoryMuteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void a();

    public abstract void b();

    public AbsStoryMuteView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
