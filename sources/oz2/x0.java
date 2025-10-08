package oz2;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelCreateUI;
import com.tencent.mm.ui.uj;
import com.tencent.mm.ui.vj;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class x0 implements InputFilter {

    /* renamed from: d */
    public final char[] f323471d = {'\n', ',', ';', '\u3001', '\uff0c', '\uff1b'};

    /* renamed from: e */
    public final /* synthetic */ ContactLabelCreateUI f323472e;

    public x0(ContactLabelCreateUI contactLabelCreateUI) {
        this.f323472e = contactLabelCreateUI;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int i16, int i17, Spanned dest, int i18, int i19) throws JSONException {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(dest, "dest");
        for (int i26 = i16; i26 < i17; i26++) {
            char[] cArr = new char[i17 - i16];
            TextUtils.getChars(source, i16, i17, cArr, 0);
            for (char c16 : this.f323471d) {
                char c17 = cArr[i26];
                uj ujVar = vj.f197778a;
                ContactLabelCreateUI contactLabelCreateUI = this.f323472e;
                if (c17 == ' ' && i18 == 0 && i26 == 0) {
                    TextView textView = contactLabelCreateUI.f134738g;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = contactLabelCreateUI.f134738g;
                    if (textView2 != null) {
                        textView2.setText(contactLabelCreateUI.getString(R.string.cx));
                    }
                    ujVar.a();
                    return "";
                }
                if (c17 == c16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactLabelCreateUI", "MMInputFilter, showInvalidMsg.", null);
                    TextView textView3 = contactLabelCreateUI.f134738g;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    TextView textView4 = contactLabelCreateUI.f134738g;
                    if (textView4 != null) {
                        textView4.setText(contactLabelCreateUI.getString(R.string.cx));
                    }
                    ujVar.a();
                    return "";
                }
            }
        }
        return null;
    }
}
