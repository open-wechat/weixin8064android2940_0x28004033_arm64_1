package com.tencent.mm.plugin.facedetectlight.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class PreviewFrameLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public double f94676d;

    public PreviewFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f94676d = 1.3333333333333333d;
    }

    public double getmAspectRatio() {
        return this.f94676d;
    }

    public void setAspectRatio(double d16) {
        if (d16 <= 0.0d) {
            throw new IllegalArgumentException();
        }
        if (this.f94676d != d16) {
            this.f94676d = d16;
            requestLayout();
        }
    }
}
