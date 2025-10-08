package fq0;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes7.dex */
public final class x0 extends InputFilter.LengthFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f232805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(c1 c1Var, int i16) {
        super(i16);
        this.f232805d = c1Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        CharSequence charSequenceFilter = super.filter(charSequence, i16, i17, spanned, i18, i19);
        if (charSequenceFilter != null) {
            c1 c1Var = this.f232805d;
            d05.e.launchUI$default(c1Var, null, null, new w0(c1Var, null), 3, null);
        }
        return charSequenceFilter;
    }
}
