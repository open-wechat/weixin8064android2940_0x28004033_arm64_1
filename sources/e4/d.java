package e4;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f218373a;

    /* renamed from: b, reason: collision with root package name */
    public final TextDirectionHeuristic f218374b;

    /* renamed from: c, reason: collision with root package name */
    public final int f218375c;

    /* renamed from: d, reason: collision with root package name */
    public final int f218376d;

    public d(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i16, int i17) {
        if (Build.VERSION.SDK_INT >= 29) {
            new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i16).setHyphenationFrequency(i17).setTextDirection(textDirectionHeuristic).build();
        }
        this.f218373a = textPaint;
        this.f218374b = textDirectionHeuristic;
        this.f218375c = i16;
        this.f218376d = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof e4.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            e4.d r7 = (e4.d) r7
            int r1 = r7.f218375c
            int r3 = r6.f218375c
            if (r3 == r1) goto L15
        L12:
            r1 = r2
            goto L9b
        L15:
            int r1 = r6.f218376d
            int r3 = r7.f218376d
            if (r1 == r3) goto L1c
            goto L12
        L1c:
            android.text.TextPaint r1 = r6.f218373a
            float r3 = r1.getTextSize()
            android.text.TextPaint r4 = r7.f218373a
            float r5 = r4.getTextSize()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L2d
            goto L12
        L2d:
            float r3 = r1.getTextScaleX()
            float r5 = r4.getTextScaleX()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L3a
            goto L12
        L3a:
            float r3 = r1.getTextSkewX()
            float r5 = r4.getTextSkewX()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L47
            goto L12
        L47:
            float r3 = r1.getLetterSpacing()
            float r5 = r4.getLetterSpacing()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L54
            goto L12
        L54:
            java.lang.String r3 = r1.getFontFeatureSettings()
            java.lang.String r5 = r4.getFontFeatureSettings()
            boolean r3 = android.text.TextUtils.equals(r3, r5)
            if (r3 != 0) goto L63
            goto L12
        L63:
            int r3 = r1.getFlags()
            int r5 = r4.getFlags()
            if (r3 == r5) goto L6e
            goto L12
        L6e:
            android.os.LocaleList r3 = r1.getTextLocales()
            android.os.LocaleList r5 = r4.getTextLocales()
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L7d
            goto L12
        L7d:
            android.graphics.Typeface r3 = r1.getTypeface()
            if (r3 != 0) goto L8a
            android.graphics.Typeface r1 = r4.getTypeface()
            if (r1 == 0) goto L9a
            goto L12
        L8a:
            android.graphics.Typeface r1 = r1.getTypeface()
            android.graphics.Typeface r3 = r4.getTypeface()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9a
            goto L12
        L9a:
            r1 = r0
        L9b:
            if (r1 != 0) goto L9e
            return r2
        L9e:
            android.text.TextDirectionHeuristic r1 = r6.f218374b
            android.text.TextDirectionHeuristic r7 = r7.f218374b
            if (r1 == r7) goto La5
            return r2
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.d.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        TextPaint textPaint = this.f218373a;
        return f4.c.b(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f218374b, Integer.valueOf(this.f218375c), Integer.valueOf(this.f218376d));
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("{");
        StringBuilder sb7 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f218373a;
        sb7.append(textPaint.getTextSize());
        sb6.append(sb7.toString());
        sb6.append(", textScaleX=" + textPaint.getTextScaleX());
        sb6.append(", textSkewX=" + textPaint.getTextSkewX());
        int i16 = Build.VERSION.SDK_INT;
        sb6.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb6.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb6.append(", textLocale=" + textPaint.getTextLocales());
        sb6.append(", typeface=" + textPaint.getTypeface());
        if (i16 >= 26) {
            sb6.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb6.append(", textDir=" + this.f218374b);
        sb6.append(", breakStrategy=" + this.f218375c);
        sb6.append(", hyphenationFrequency=" + this.f218376d);
        sb6.append("}");
        return sb6.toString();
    }

    public d(PrecomputedText.Params params) {
        this.f218373a = params.getTextPaint();
        this.f218374b = params.getTextDirection();
        this.f218375c = params.getBreakStrategy();
        this.f218376d = params.getHyphenationFrequency();
    }
}
