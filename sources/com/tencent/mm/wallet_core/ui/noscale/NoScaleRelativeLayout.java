package com.tencent.mm.wallet_core.ui.noscale;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import ba5.c;
import r75.a0;

/* loaded from: classes3.dex */
public class NoScaleRelativeLayout extends RelativeLayout implements a0 {
    public NoScaleRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        c.b(this);
    }

    public NoScaleRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
