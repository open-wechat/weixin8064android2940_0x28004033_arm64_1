package am1;

import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class c implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequence);
        boolean z16 = x8.f182599a;
        spannableStringBuilderValueOf.setSpan(new r1(SystemClock.elapsedRealtime()), 0, spannableStringBuilderValueOf.length(), 18);
        return spannableStringBuilderValueOf;
    }
}
