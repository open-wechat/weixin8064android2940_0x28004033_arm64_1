package com.tencent.mm.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public class PressAlphaImageView extends WeImageView {

    /* renamed from: r, reason: collision with root package name */
    public float f196895r;

    public PressAlphaImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196895r = 0.7f;
        super.setOnTouchListener(new j6(this));
    }

    @Override // android.view.View
    @Deprecated
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        nh5.a.g(null, false);
    }

    public void setPressAlpha(float f16) {
        this.f196895r = f16;
    }
}
