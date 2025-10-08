package q52;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.c7;
import com.tencent.mm.feature.emoji.ua;
import com.tencent.mm.smiley.w1;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final String a(Context context, String str, int i16) throws Resources.NotFoundException {
        String string = context.getResources().getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return str.length() == 0 ? string : "\u3001".concat(string);
    }

    public final String b(Context context, String text, String regex) throws Resources.NotFoundException {
        String strT;
        String str;
        List<com.tencent.mm.smiley.q0> listX0;
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(regex, "regex");
        ((ua) ((c7) bv4.n0.c(c7.class))).getClass();
        SpannableString spannableStringSa = w1.ga().sa(text, true);
        com.tencent.mm.smiley.q0[] q0VarArr = (com.tencent.mm.smiley.q0[]) spannableStringSa.getSpans(0, spannableStringSa.length(), com.tencent.mm.smiley.q0.class);
        kotlin.jvm.internal.o.d(q0VarArr);
        String str2 = "";
        if (!(q0VarArr.length == 0)) {
            str = "" + a(context, "", R.string.evu);
            if (q0VarArr.length == 0) {
                listX0 = ph5.p0.f327427d;
            } else {
                listX0 = ph5.z.x0(q0VarArr);
                Collections.reverse(listX0);
            }
            for (com.tencent.mm.smiley.q0 q0Var : listX0) {
                int i18 = q0Var.f182859f;
                if (i18 >= 0 && i18 < text.length() && (i17 = q0Var.f182860g) > (i16 = q0Var.f182859f) && i17 <= text.length()) {
                    text = wk5.n0.X(text, i16, i17, "").toString();
                }
            }
            strT = text;
        } else {
            strT = text;
            str = "";
        }
        if (wk5.n0.A(strT, "\n", false, 2, null)) {
            str = str + a(context, str, R.string.evv);
            strT = wk5.i0.t(strT, "\n", "", false, 4, null);
        }
        Matcher matcher = Pattern.compile(regex).matcher(strT);
        while (matcher.find()) {
            str2 = str2 + matcher.group();
        }
        if (str2.length() > 0) {
            str = str.length() == 0 ? str + '\u300c' + str2 + '\u300d' : str + "\u3001\u300c" + str2 + '\u300d';
        }
        if (str.length() == 0) {
            return str;
        }
        String string = context.getResources().getString(R.string.evw, str);
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
