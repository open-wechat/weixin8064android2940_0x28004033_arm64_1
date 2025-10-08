package sh1;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes7.dex */
public final class z3 extends MetricAffectingSpan {

    /* renamed from: d */
    public final int f356460d = (int) ((k4.f356287n.getTextSize() - k4.f356285i.getTextSize()) / 2.0f);

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp5) {
        kotlin.jvm.internal.o.g(tp5, "tp");
        tp5.baselineShift += this.f356460d;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint tp5) {
        kotlin.jvm.internal.o.g(tp5, "tp");
        tp5.baselineShift += this.f356460d;
    }
}
