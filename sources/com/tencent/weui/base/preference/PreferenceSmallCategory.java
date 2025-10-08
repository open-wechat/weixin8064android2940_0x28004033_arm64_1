package com.tencent.weui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class PreferenceSmallCategory extends PreferenceCategory {
    public PreferenceSmallCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreferenceSmallCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setLayoutResource(R.layout.c08);
    }
}
