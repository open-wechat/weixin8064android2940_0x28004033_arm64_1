package ww4;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.tencent.mm.ui.oj;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends MetricAffectingSpan {
    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        oj.p0(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        o.g(paint, "paint");
        oj.p0(paint);
    }
}
