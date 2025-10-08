package od2;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes7.dex */
public final class x3 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f318681d;

    public x3(z3 z3Var) {
        this.f318681d = z3Var;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        boolean zContentEquals = charSequence.toString().contentEquals("\n");
        z3 z3Var = this.f318681d;
        if (zContentEquals) {
            z3Var.f318757m = false;
            return "";
        }
        if (!charSequence.toString().contentEquals(" ")) {
            z3Var.f318757m = false;
        } else {
            if (z3Var.f318757m) {
                return "";
            }
            z3Var.f318757m = true;
        }
        return null;
    }
}
