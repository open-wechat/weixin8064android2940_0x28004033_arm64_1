package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class mq implements k55.o {

    /* renamed from: a */
    public final /* synthetic */ SignatureEditText f124655a;

    public mq(SignatureEditText signatureEditText) {
        this.f124655a = signatureEditText;
    }

    @Override // k55.o
    public void a(Editable editable, CharSequence charSequence, int i16, int i17) {
        if (charSequence == null || editable == null) {
            return;
        }
        Pattern patternCompile = Pattern.compile("(?m)^[ \t]*\r?\n");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(charSequence).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        this.f124655a.setText(editable.replace(i16, i17 + i16, strReplaceAll));
    }
}
