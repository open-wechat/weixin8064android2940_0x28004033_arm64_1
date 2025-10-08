package uk4;

import android.text.SpannableString;
import android.text.Spanned;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.q0;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;

/* loaded from: classes6.dex */
public class r extends q3 {

    /* renamed from: h */
    public final /* synthetic */ WebViewRedesignInputFooter f373936h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(WebViewRedesignInputFooter webViewRedesignInputFooter, int i16, o3 o3Var) {
        super(i16, o3Var);
        this.f373936h = webViewRedesignInputFooter;
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (charSequence == null) {
            return "";
        }
        String string = spanned.toString();
        o3 o3Var = o3.MODE_CHINESE_AS_3;
        int iE = q3.e(string, o3Var);
        int iE2 = q3.e((!x8.J0(charSequence) || i18 >= i19) ? spanned.toString() + charSequence.toString() : spanned.toString().substring(0, i18) + spanned.toString().substring(i19), o3Var);
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373936h;
        int i26 = webViewRedesignInputFooter.f177152y;
        int i27 = i26 - webViewRedesignInputFooter.f177153z;
        if (i27 > i26 || i27 <= 0) {
            i27 = i26;
        }
        if (iE2 < i26) {
            if (iE2 <= i27) {
                webViewRedesignInputFooter.f177146s.setVisibility(8);
                return charSequence;
            }
            webViewRedesignInputFooter.f177146s.setVisibility(0);
            webViewRedesignInputFooter.f177146s.setText(x8.z1(webViewRedesignInputFooter.f177149v.getString(R.string.l66), Integer.valueOf(i26 - iE2)));
            return charSequence;
        }
        String strZ1 = x8.z1(webViewRedesignInputFooter.f177149v.getString(R.string.l67), Integer.valueOf(webViewRedesignInputFooter.f177152y));
        webViewRedesignInputFooter.f177146s.setVisibility(0);
        webViewRedesignInputFooter.f177146s.setText(strZ1);
        int iMax = Math.max(i26 - iE, 0);
        if (iMax != 0) {
            if (iMax <= 0 || iE2 <= iMax) {
                return charSequence;
            }
            CharSequence charSequenceA = z05.d.a(webViewRedesignInputFooter.getContext(), charSequence.toString());
            if (!x8.J0(charSequenceA)) {
                String string2 = charSequenceA.toString();
                int i28 = 0;
                int i29 = 0;
                for (int i36 = 0; i36 < string2.length(); i36++) {
                    i28 += string2.charAt(i36) <= '\u007f' ? 1 : 2;
                    if ((i28 % 2 != 0 ? (i28 + 1) / 2 : i28 / 2) > iMax) {
                        break;
                    }
                    i29 = i36;
                }
                if (i29 < string2.length()) {
                    i29++;
                }
                try {
                    if (charSequenceA instanceof SpannableString) {
                        q0[] q0VarArr = (q0[]) ((SpannableString) charSequenceA).getSpans(0, charSequenceA.length(), q0.class);
                        int length = q0VarArr.length;
                        int i37 = 0;
                        while (true) {
                            if (i37 >= length) {
                                break;
                            }
                            q0 q0Var = q0VarArr[i37];
                            int i38 = q0Var.f182860g;
                            if (i29 < i38 && i29 >= q0Var.f182859f) {
                                i29 = i38;
                                break;
                            }
                            i37++;
                        }
                    }
                } catch (Exception unused) {
                }
                return charSequenceA.subSequence(0, i29);
            }
        }
        return "";
    }
}
