package com.tencent.mm.plugin.finder.live.widget;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ig implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public static final ig f112090d = new ig();

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        kotlin.jvm.internal.o.d(charSequence);
        Pattern patternCompile = Pattern.compile("\\s");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(charSequence).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }
}
