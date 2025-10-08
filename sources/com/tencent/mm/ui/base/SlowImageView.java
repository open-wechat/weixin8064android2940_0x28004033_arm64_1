package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import tw4.b9;

/* loaded from: classes13.dex */
public class SlowImageView extends ImageView {
    public SlowImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setImageLoader(b9 b9Var) {
        b9Var.a(this);
    }

    public SlowImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
