package ap2;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes6.dex */
public final class t implements InputFilter {

    /* renamed from: d */
    public final /* synthetic */ w f8562d;

    public t(w wVar) {
        this.f8562d = wVar;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        boolean zContentEquals = charSequence.toString().contentEquals("\n");
        w wVar = this.f8562d;
        if (zContentEquals) {
            wVar.f8578t = false;
            return "";
        }
        if (!charSequence.toString().contentEquals(" ")) {
            wVar.f8578t = false;
        } else {
            if (wVar.f8578t) {
                return "";
            }
            wVar.f8578t = true;
        }
        return null;
    }
}
