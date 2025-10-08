package oz2;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.ui.vj;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class m4 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final char[] f323370d = {'\n', ',', ';', '\u3001', '\uff0c', '\uff1b'};

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n4 f323371e;

    public m4(n4 n4Var) {
        this.f323371e = n4Var;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int i16, int i17, Spanned dest, int i18, int i19) throws JSONException {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(dest, "dest");
        for (int i26 = i16; i26 < i17; i26++) {
            char[] cArr = new char[i17 - i16];
            TextUtils.getChars(source, i16, i17, cArr, 0);
            for (char c16 : this.f323370d) {
                char c17 = cArr[i26];
                if (c17 == ' ' && i18 == 0 && i26 == 0) {
                    return "";
                }
                if (c17 == c16) {
                    n4 n4Var = this.f323371e;
                    n4Var.b();
                    n4Var.b().setVisibility(8);
                    vj.f197778a.a();
                    co.a.makeText(n4Var.b().getContext(), n4Var.b().getContext().getString(R.string.f45801cw), 0).show();
                    return "";
                }
            }
        }
        return null;
    }
}
