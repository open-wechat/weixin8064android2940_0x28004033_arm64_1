package bm1;

import android.text.InputFilter;
import android.text.Spanned;
import wk5.n0;

/* loaded from: classes3.dex */
public final class a implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f16983d;

    public a(CharSequence charSequence) {
        this.f16983d = charSequence;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        for (int i26 = 0; i26 < charSequence.length(); i26++) {
            if (!n0.z(this.f16983d, charSequence.charAt(i26), false, 2, null)) {
                return "";
            }
        }
        return charSequence;
    }
}
