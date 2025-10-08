package qc2;

import android.text.InputFilter;
import android.text.Spanned;
import wk5.n0;

/* loaded from: classes.dex */
public final class v implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public static final v f335520d = new v();

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        kotlin.jvm.internal.o.d(spanned);
        boolean z16 = false;
        if (n0.f0(spanned, "0", false, 2, null)) {
            return "";
        }
        String string = charSequence.toString();
        String string2 = spanned.toString();
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = string2.substring(0, i18);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        String strSubstring2 = string.substring(i16, i17);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        String strSubstring3 = string2.substring(i19, spanned.length());
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        sb6.append(strSubstring3);
        Integer numG = wk5.h0.g(sb6.toString().toString());
        int iIntValue = numG != null ? numG.intValue() : -1;
        if (iIntValue >= 0 && iIntValue < 1000) {
            z16 = true;
        }
        return z16 ? charSequence : "";
    }
}
