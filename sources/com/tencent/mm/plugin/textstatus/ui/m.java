package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes2.dex */
public final class m implements LineHeightSpan {

    /* renamed from: d, reason: collision with root package name */
    public final int f164144d;

    public m(int i16) {
        this.f164144d = i16;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fm6) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(fm6, "fm");
        int i26 = fm6.descent;
        int i27 = i26 - fm6.ascent;
        if (i27 <= 0) {
            return;
        }
        int i28 = this.f164144d;
        int iRound = Math.round(i26 * ((i28 * 1.0f) / i27));
        fm6.descent = iRound;
        fm6.ascent = iRound - i28;
    }
}
