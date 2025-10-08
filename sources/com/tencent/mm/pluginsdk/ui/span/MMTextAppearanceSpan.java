package com.tencent.mm.pluginsdk.ui.span;

import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;
import com.tencent.mm.ui.oj;

/* loaded from: classes4.dex */
public class MMTextAppearanceSpan extends TextAppearanceSpan {
    @Override // android.text.style.TextAppearanceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        oj.o0(textPaint, 0.1f);
    }
}
