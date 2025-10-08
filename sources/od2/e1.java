package od2;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes3.dex */
public final class e1 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f318098d;

    public e1(g1 g1Var) {
        this.f318098d = g1Var;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        boolean zContentEquals = charSequence.toString().contentEquals("\n");
        g1 g1Var = this.f318098d;
        if (zContentEquals) {
            g1Var.f318184v = false;
            return "";
        }
        if (!charSequence.toString().contentEquals(" ")) {
            g1Var.f318184v = false;
        } else {
            if (g1Var.f318184v) {
                return "";
            }
            g1Var.f318184v = true;
        }
        return null;
    }
}
