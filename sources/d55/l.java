package d55;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import com.tencent.mm.ui.widget.cedit.api.MMFlexEditText;

/* loaded from: classes7.dex */
public final class l implements TextWatcher {

    /* renamed from: d */
    public final iw4.c f208223d = new iw4.c();

    /* renamed from: e */
    public boolean f208224e;

    /* renamed from: f */
    public Character f208225f;

    /* renamed from: g */
    public final /* synthetic */ MMFlexEditText f208226g;

    public l(MMFlexEditText mMFlexEditText) {
        this.f208226g = mMFlexEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f208226g.getSizeAnimController().cancel();
        if (editable instanceof SpannableStringBuilder) {
            if (!this.f208224e) {
                if (editable.length() > 0) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) editable;
                    if (spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                        spannableStringBuilder.append('\u200b');
                        return;
                    }
                    return;
                }
                return;
            }
            Character ch6 = this.f208225f;
            if (ch6 != null && ch6.charValue() == '\u200b') {
                if (editable.length() > 0) {
                    SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) editable;
                    if (spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == '\n') {
                        spannableStringBuilder2.delete(spannableStringBuilder2.length() - 1, spannableStringBuilder2.length());
                    }
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        boolean z16 = i17 > i18;
        this.f208224e = z16;
        if (!z16 || charSequence == null) {
            return;
        }
        this.f208225f = Character.valueOf(charSequence.charAt(i16));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (charSequence instanceof SpannableStringBuilder) {
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            iw4.c cVar = this.f208223d;
            if (spannableStringBuilder.getSpanStart(cVar) == -1) {
                spannableStringBuilder.removeSpan(cVar);
                spannableStringBuilder.setSpan(cVar, 0, charSequence.length(), 18);
            }
        }
    }
}
