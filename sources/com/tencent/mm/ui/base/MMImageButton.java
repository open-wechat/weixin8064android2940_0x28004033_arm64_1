package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import is4.a;

/* loaded from: classes.dex */
public class MMImageButton extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f185851d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f185852e;

    public MMImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        this.f185851d.setEnabled(z16);
        this.f185852e.setEnabled(z16);
    }

    public void setImageDrawable(Drawable drawable) {
        this.f185852e.setImageDrawable(drawable);
        this.f185852e.setVisibility(0);
        this.f185851d.setVisibility(8);
    }

    public void setImageRsource(int i16) {
        setImageDrawable(a.i(getContext(), i16));
    }

    public void setText(String str) {
        this.f185851d.setText(str);
        this.f185851d.setVisibility(0);
        this.f185852e.setVisibility(8);
    }

    public MMImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(context);
        this.f185852e = imageView;
        imageView.setLayoutParams(layoutParams);
        addView(this.f185852e);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        TextView textView = new TextView(context);
        this.f185851d = textView;
        textView.setLayoutParams(layoutParams2);
        this.f185851d.setClickable(false);
        this.f185851d.setFocusable(false);
        this.f185851d.setFocusableInTouchMode(false);
        this.f185851d.setTextColor(a.e(context, R.color.f36259yv));
        addView(this.f185851d);
    }

    public void setText(int i16) {
        this.f185851d.setText(i16);
        this.f185851d.setVisibility(0);
        this.f185852e.setVisibility(8);
    }
}
