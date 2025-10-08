package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes7.dex */
public class ChatFooterBottom extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f179811d;

    public ChatFooterBottom(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179811d = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        return super.getLayoutParams();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        View.MeasureSpec.getSize(i16);
        View.MeasureSpec.getSize(i17);
        if (this.f179811d) {
            setVisibility(8);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
            i17 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
            i16 = iMakeMeasureSpec;
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
    }

    public void setIsHide(boolean z16) {
        this.f179811d = z16;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (i16 == 0) {
            this.f179811d = false;
        }
        super.setVisibility(i16);
    }

    public ChatFooterBottom(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179811d = false;
    }
}
