package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.style.MetricAffectingSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class SnsTextView extends TextView {

    /* renamed from: d */
    public char f157671d;

    /* renamed from: e */
    public String f157672e;

    public SnsTextView(Context context) {
        super(context);
        this.f157671d = (char) 0;
        this.f157672e = "";
    }

    public final void a(CharSequence charSequence, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("tryToFix", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
        if (metricAffectingSpanArr == null || metricAffectingSpanArr.length <= 0) {
            this.f157671d = 'd';
        } else {
            spannableStringBuilder.insert(spannableStringBuilder.getSpanStart(metricAffectingSpanArr[0]) - 1, (CharSequence) " ");
            this.f157671d = (char) (this.f157671d + 1);
        }
        setText(spannableStringBuilder);
        onMeasure(i16, i17);
        SnsMethodCalculate.markEndTimeMs("tryToFix", "com.tencent.mm.plugin.sns.ui.SnsTextView");
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        SnsMethodCalculate.markStartTimeMs("getBaseline", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        try {
            int baseline = super.getBaseline();
            SnsMethodCalculate.markEndTimeMs("getBaseline", "com.tencent.mm.plugin.sns.ui.SnsTextView");
            return baseline;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsTextView", th6, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("getBaseline", "com.tencent.mm.plugin.sns.ui.SnsTextView");
            return -1;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        try {
            super.onDraw(canvas);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsTextView", th6, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.SnsTextView");
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        super.onLayout(z16, i16, i17, i18, i19);
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsTextView");
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        int i18 = vn.v1.f384945m.f384870p;
        if (i18 == 1 || i18 == -1) {
            try {
                super.onMeasure(i16, i17);
                this.f157671d = (char) 0;
            } catch (IndexOutOfBoundsException e16) {
                char c16 = this.f157671d;
                if (c16 < 3) {
                    try {
                        a(getText(), i16, i17);
                    } catch (IndexOutOfBoundsException unused) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTextView", "tryToFix error set origintext " + com.tencent.mm.sdk.platformtools.x8.K0(this.f157672e), null);
                        setText(this.f157672e);
                        onMeasure(i16, i17);
                        this.f157671d = (char) (this.f157671d + 1);
                    }
                } else {
                    if (c16 != 3) {
                        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.SnsTextView");
                        throw e16;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTextView", "fix error set origintext " + com.tencent.mm.sdk.platformtools.x8.K0(this.f157672e), null);
                    setText(this.f157672e);
                    onMeasure(i16, i17);
                    this.f157671d = (char) (this.f157671d + 1);
                }
                SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.SnsTextView");
                return;
            }
        } else {
            super.onMeasure(i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.SnsTextView");
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        try {
            boolean zOnPreDraw = super.onPreDraw();
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsTextView");
            return zOnPreDraw;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsTextView");
            return true;
        }
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("onTextContextMenuItem", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i16);
        SnsMethodCalculate.markEndTimeMs("onTextContextMenuItem", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        return zOnTextContextMenuItem;
    }

    public void setOriginText(String str) {
        SnsMethodCalculate.markStartTimeMs("setOriginText", "com.tencent.mm.plugin.sns.ui.SnsTextView");
        this.f157672e = str;
        SnsMethodCalculate.markEndTimeMs("setOriginText", "com.tencent.mm.plugin.sns.ui.SnsTextView");
    }

    public SnsTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157671d = (char) 0;
        this.f157672e = "";
    }
}
