package hj3;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;

/* loaded from: classes10.dex */
public final class w1 {
    public w1(kotlin.jvm.internal.i iVar) {
    }

    public final CharSequence a(String source, CharSequence charSequence, int i16) {
        int iF;
        kotlin.jvm.internal.o.g(source, "source");
        SpannableString spannableString = new SpannableString(source);
        if (charSequence == null || charSequence.length() == 0) {
            return spannableString;
        }
        int length = charSequence.length();
        int i17 = 0;
        do {
            iF = wk5.n0.F(source, charSequence.toString(), i17, false);
            if (iF != -1) {
                int i18 = iF + length;
                i17 += i18;
                spannableString.setSpan(new ForegroundColorSpan(i16), iF, i18, 33);
            }
        } while (iF != -1);
        return spannableString;
    }
}
