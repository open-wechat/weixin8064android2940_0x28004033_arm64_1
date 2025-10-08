package com.tencent.mm.plugin.finder.live.widget;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes3.dex */
public final class hg implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public static final hg f111977d = new hg();

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        String string = charSequence.toString();
        while (i16 < charSequence.length()) {
            int iCodePointAt = string.codePointAt(i16);
            int iCharCount = Character.charCount(iCodePointAt);
            if (ah.H.contains(Integer.valueOf(Character.getType(iCodePointAt)))) {
                return "";
            }
            i16 += iCharCount;
        }
        return charSequence;
    }
}
