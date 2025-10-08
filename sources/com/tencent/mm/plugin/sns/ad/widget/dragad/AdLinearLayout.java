package com.tencent.mm.plugin.sns.ad.widget.dragad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class AdLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f153788d;

    public AdLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
        super.onLayout(z16, i16, i17, i18, i19);
        FrameLayout frameLayout = this.f153788d;
        if (frameLayout != null) {
            SnsMethodCalculate.markStartTimeMs("getParentPaddingLeft", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
            int paddingLeft = 0;
            for (ViewParent parent = frameLayout.getParent(); parent instanceof View; parent = parent.getParent()) {
                paddingLeft += ((View) parent).getPaddingLeft();
            }
            SnsMethodCalculate.markEndTimeMs("getParentPaddingLeft", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
            FrameLayout frameLayout2 = this.f153788d;
            SnsMethodCalculate.markStartTimeMs("getParentPaddingRight", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
            int paddingRight = 0;
            for (ViewParent parent2 = frameLayout2.getParent(); parent2 instanceof View; parent2 = parent2.getParent()) {
                paddingRight += ((View) parent2).getPaddingRight();
            }
            SnsMethodCalculate.markEndTimeMs("getParentPaddingRight", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
            int height = this.f153788d.getLayoutParams().height;
            if (height <= 0) {
                height = getHeight();
            }
            this.f153788d.layout(-paddingLeft, 0, getWidth() + paddingRight, height);
            m2.j("AdLinearLayout", "w=" + getWidth() + ",h=" + getHeight() + ", container.w=" + this.f153788d.getWidth() + ", container.h=" + this.f153788d.getHeight() + ", paddingLeft=" + paddingLeft + ", paddingRight=" + paddingRight, null);
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
    }

    public void setAdFullFrameContainer(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("setAdFullFrameContainer", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
        this.f153788d = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(0, 0));
        SnsMethodCalculate.markEndTimeMs("setAdFullFrameContainer", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdLinearLayout");
    }

    public AdLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
