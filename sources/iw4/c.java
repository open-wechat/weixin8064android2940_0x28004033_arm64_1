package iw4;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;

/* loaded from: classes2.dex */
public final class c implements LineHeightSpan.WithDensity {
    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt) {
    }

    @Override // android.text.style.LineHeightSpan.WithDensity
    public void chooseHeight(CharSequence charSequence, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
        int i26 = (fontMetricsInt != null ? fontMetricsInt.descent : 0) - (fontMetricsInt != null ? fontMetricsInt.ascent : 0);
        int iB = textPaint == null ? -1 : fi5.d.b(textPaint.getTextSize() * 1.45f);
        if (iB != i26) {
            float f16 = (iB * 1.0f) / i26;
            if (fontMetricsInt != null) {
                int iRound = Math.round(fontMetricsInt.descent * f16);
                fontMetricsInt.descent = iRound;
                fontMetricsInt.ascent = iRound - iB;
            }
        }
    }
}
