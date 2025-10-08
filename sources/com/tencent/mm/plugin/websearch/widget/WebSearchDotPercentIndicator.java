package com.tencent.mm.plugin.websearch.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class WebSearchDotPercentIndicator extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public LayoutInflater f171686d;

    /* renamed from: e, reason: collision with root package name */
    public int f171687e;

    public WebSearchDotPercentIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f171686d = LayoutInflater.from(context);
    }

    public void setDotsNum(int i16) {
        if (i16 <= 1) {
            i16 = 8;
        }
        this.f171687e = i16;
        removeAllViews();
        for (int i17 = 0; i17 < this.f171687e; i17++) {
            addView((ImageView) this.f171686d.inflate(R.layout.bd9, (ViewGroup) this, false));
        }
    }

    public void setPercent(float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        int iRint = (int) Math.rint(f16 * this.f171687e);
        int i16 = 0;
        while (i16 < iRint && i16 < getChildCount()) {
            ((ImageView) getChildAt(i16)).setImageResource(R.drawable.ae6);
            i16++;
        }
        while (i16 < getChildCount()) {
            ((ImageView) getChildAt(i16)).setImageResource(R.drawable.f38630ae5);
            i16++;
        }
    }

    public WebSearchDotPercentIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f171686d = LayoutInflater.from(context);
    }
}
