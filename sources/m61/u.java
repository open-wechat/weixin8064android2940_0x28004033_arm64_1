package m61;

import android.graphics.Paint;

/* loaded from: classes12.dex */
public class u extends pe1.a {
    public u(v vVar, float f16, int i16) {
        super(f16, i16);
    }

    @Override // pe1.a, android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt == null || this.f326740d < fontMetricsInt.bottom - fontMetricsInt.top) {
            return;
        }
        super.chooseHeight(charSequence, i16, i17, i18, i19, fontMetricsInt);
    }
}
