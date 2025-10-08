package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import hh0.a;
import r75.a0;
import tw4.s8;

/* loaded from: classes7.dex */
public class MaskLayout extends RelativeLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f186043d;

    /* renamed from: e, reason: collision with root package name */
    public View f186044e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f186045f;

    public MaskLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(s8 s8Var) {
        removeView(this.f186043d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iOrdinal = s8Var.ordinal();
        if (iOrdinal == 0) {
            layoutParams.addRule(11);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                layoutParams.addRule(12);
                layoutParams.addRule(11);
            } else if (iOrdinal != 3) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else {
                layoutParams.addRule(12);
                layoutParams.addRule(9);
            }
        }
        addView(this.f186043d, layoutParams);
    }

    public void b(Bitmap bitmap, s8 s8Var) {
        a(s8Var);
        this.f186043d.setImageBitmap(bitmap);
    }

    public View getContentView() {
        return this.f186044e;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.cgi);
        this.f186044e = viewFindViewById;
        if (viewFindViewById == null) {
            this.f186044e = new View(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.f186044e.setLayoutParams(layoutParams);
            addView(this.f186044e);
        }
        ImageView imageView = new ImageView(getContext());
        this.f186043d = imageView;
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f186043d.setImageDrawable(this.f186045f);
        addView(this.f186043d);
    }

    public void setMaskBitmap(Bitmap bitmap) {
        a(s8.SUBSCRIPT_DRAWABLE_DIRECTION_ALL);
        this.f186043d.setImageBitmap(bitmap);
    }

    public void setMaskDrawable(Drawable drawable) {
        a(s8.SUBSCRIPT_DRAWABLE_DIRECTION_ALL);
        this.f186043d.setImageDrawable(drawable);
    }

    public MaskLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261591u, i16, 0);
        this.f186045f = typedArrayObtainStyledAttributes.getDrawable(5);
        typedArrayObtainStyledAttributes.recycle();
    }
}
