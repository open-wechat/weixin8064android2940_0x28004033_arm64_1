package c3;

import android.view.inputmethod.ExtractedText;
import w2.m1;

/* loaded from: classes12.dex */
public abstract class q {
    public static final ExtractedText a(e0 e0Var) {
        kotlin.jvm.internal.o.g(e0Var, "<this>");
        ExtractedText extractedText = new ExtractedText();
        w2.d dVar = e0Var.f19282a;
        String str = dVar.f388478d;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j16 = e0Var.f19283b;
        extractedText.selectionStart = m1.f(j16);
        extractedText.selectionEnd = m1.e(j16);
        extractedText.flags = !wk5.n0.z(dVar.f388478d, '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}
