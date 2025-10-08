package x2;

import android.graphics.Rect;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes12.dex */
public abstract class j {
    public static final Rect a(TextPaint textPaint, CharSequence text, int i16, int i17) {
        int i18 = i16;
        kotlin.jvm.internal.o.g(textPaint, "<this>");
        kotlin.jvm.internal.o.g(text, "text");
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(i18 + (-1), i17, MetricAffectingSpan.class) != i17) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i18 < i17) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i18, i17, MetricAffectingSpan.class);
                    MetricAffectingSpan[] spans = (MetricAffectingSpan[]) spanned.getSpans(i18, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    kotlin.jvm.internal.o.f(spans, "spans");
                    for (MetricAffectingSpan metricAffectingSpan : spans) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        i.a(textPaint2, text, i18, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(text.toString(), i18, iNextSpanTransition, rect2);
                    }
                    rect.right += rect2.width();
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i18 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            i.a(textPaint, text, i18, i17, rect3);
        } else {
            textPaint.getTextBounds(text.toString(), i18, i17, rect3);
        }
        return rect3;
    }
}
