package com.tencent.mm.plugin.sns.ui;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class z1 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final int f161767a;

    public z1(int i16) {
        this.f161767a = i16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView$RoundCornerOutlineProvider");
        RectF rectF = new RectF(0.0f, 0.0f, view != null ? view.getMeasuredWidth() : 0.0f, view != null ? view.getMeasuredHeight() : 0.0f);
        int i16 = Build.VERSION.SDK_INT;
        int i17 = this.f161767a;
        if (i16 >= 32) {
            if (outline != null) {
                outline.setPath(com.tencent.mm.ui.ok.c(rectF, i17, i17, i17, i17, 0.6f));
            }
        } else if (outline != null) {
            Rect rect = new Rect();
            rectF.roundOut(rect);
            outline.setRoundRect(rect, i17);
        }
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView$RoundCornerOutlineProvider");
    }
}
