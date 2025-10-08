package com.tencent.mm.wallet_core.ui.noscale;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import ba5.c;
import r75.a0;

/* loaded from: classes3.dex */
public class NoScaleImageView extends AppCompatImageView implements a0 {
    public NoScaleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        c.b(this);
    }

    public NoScaleImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
