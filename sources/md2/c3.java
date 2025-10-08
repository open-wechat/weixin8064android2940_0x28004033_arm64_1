package md2;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;

/* loaded from: classes3.dex */
public final class c3 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f303985d;

    public c3(EditText editText) {
        this.f303985d = editText;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        EditText editText = this.f303985d;
        if (editText != null) {
            editText.getText();
        }
        if (charSequence.toString().contentEquals("\n")) {
            return "";
        }
        return null;
    }
}
