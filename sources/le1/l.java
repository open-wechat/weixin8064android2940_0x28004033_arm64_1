package le1;

import android.graphics.Paint;

/* loaded from: classes12.dex */
public final class l extends pe1.a {
    public l(float f16) {
        super(f16, 17);
    }

    @Override // pe1.a, android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null && fontMetricsInt.bottom - fontMetricsInt.top <= this.f326740d) {
            super.chooseHeight(charSequence, i16, i17, i18, i19, fontMetricsInt);
        }
    }
}
