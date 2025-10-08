package vi2;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes.dex */
public final class b0 implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (charSequence == null) {
            return charSequence;
        }
        String string = charSequence.toString();
        return wk5.n0.A(string, "\n", false, 2, null) ? wk5.i0.t(string, "\n", "", false, 4, null) : charSequence;
    }
}
