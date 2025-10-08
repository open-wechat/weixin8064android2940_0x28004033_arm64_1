package com.tencent.mm.plugin.wallet_core.utils;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;
import com.tencent.mm.ui.oj;

/* loaded from: classes4.dex */
public class WcPayTextApppearanceSpan extends TextAppearanceSpan {

    /* renamed from: d, reason: collision with root package name */
    public Typeface f170811d;

    /* renamed from: e, reason: collision with root package name */
    public int f170812e;

    public WcPayTextApppearanceSpan(String str, int i16, int i17, ColorStateList colorStateList, ColorStateList colorStateList2) {
        super(str, i16, i17, colorStateList, colorStateList2);
        this.f170811d = Typeface.DEFAULT;
        this.f170812e = 0;
    }

    @Override // android.text.style.TextAppearanceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        super.updateMeasureState(textPaint);
        int i16 = this.f170812e;
        if (i16 == 1) {
            oj.o0(textPaint, 0.8f);
        } else if (i16 != 3) {
            this.f170812e = 0;
        } else {
            this.f170812e = 1;
        }
        textPaint.setTypeface(Typeface.create(this.f170811d, this.f170812e));
    }
}
