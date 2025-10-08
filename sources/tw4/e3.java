package tw4;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.ui.vj;

/* loaded from: classes.dex */
public class e3 implements InputFilter {

    /* renamed from: d */
    public final char[] f367613d = {'\n', ',', ';', '\u3001', '\uff0c', '\uff1b'};

    /* renamed from: e */
    public final /* synthetic */ f3 f367614e;

    public e3(f3 f3Var) {
        this.f367614e = f3Var;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        for (int i26 = i16; i26 < i17; i26++) {
            char[] cArr = new char[i17 - i16];
            TextUtils.getChars(charSequence, i16, i17, cArr, 0);
            for (char c16 : this.f367613d) {
                char c17 = cArr[i26];
                if (c17 == ' ' && i18 == 0 && i26 == 0) {
                    return "";
                }
                if (c17 == c16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMHalfBottomDialog", "MMInputFilter, showInvaildMsg.", null);
                    f3 f3Var = this.f367614e;
                    f3Var.R.setVisibility(0);
                    f3Var.R.setText(f3Var.P.getResources().getString(R.string.cx));
                    vj.a();
                    return "";
                }
            }
        }
        return null;
    }
}
