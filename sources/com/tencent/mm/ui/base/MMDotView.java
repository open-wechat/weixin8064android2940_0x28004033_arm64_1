package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import hh0.a;

/* loaded from: classes7.dex */
public class MMDotView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f185728d;

    /* renamed from: e, reason: collision with root package name */
    public int f185729e;

    /* renamed from: f, reason: collision with root package name */
    public int f185730f;

    public MMDotView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185728d = 9;
        this.f185729e = R.drawable.ats;
        this.f185730f = R.drawable.atq;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261584n);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        setDotCount(resourceId);
    }

    public void setDarkStyle(boolean z16) {
        if (z16) {
            this.f185729e = R.drawable.att;
            this.f185730f = R.drawable.atr;
        } else {
            this.f185729e = R.drawable.ats;
            this.f185730f = R.drawable.atq;
        }
    }

    public void setDotCount(int i16) {
        if (i16 < 0) {
            return;
        }
        if (i16 > this.f185728d) {
            m2.j("MicroMsg.MMDotView", "large than max count", null);
            i16 = this.f185728d;
        }
        removeAllViews();
        while (i16 != 0) {
            ImageView imageView = (ImageView) View.inflate(getContext(), R.layout.c1t, null);
            imageView.setImageResource(this.f185729e);
            addView(imageView);
            i16--;
        }
        ImageView imageView2 = (ImageView) getChildAt(0);
        if (imageView2 != null) {
            imageView2.setImageResource(this.f185730f);
        }
    }

    public void setInvertedStyle(boolean z16) {
        if (z16) {
            this.f185729e = R.drawable.atq;
            this.f185730f = R.drawable.ats;
        } else {
            this.f185729e = R.drawable.ats;
            this.f185730f = R.drawable.atq;
        }
    }

    public void setMaxCount(int i16) {
        this.f185728d = i16;
    }

    public void setSelectedDot(int i16) {
        if (i16 >= getChildCount()) {
            i16 = getChildCount() - 1;
        } else if (i16 < 0) {
            i16 = 0;
        }
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            ((ImageView) getChildAt(i17)).setImageResource(this.f185729e);
        }
        ImageView imageView = (ImageView) getChildAt(i16);
        if (imageView != null) {
            imageView.setImageResource(this.f185730f);
        }
    }

    public MMDotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185728d = 9;
        this.f185729e = R.drawable.ats;
        this.f185730f = R.drawable.atq;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261584n);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        setDotCount(resourceId);
    }
}
