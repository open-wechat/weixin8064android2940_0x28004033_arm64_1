package tp1;

import android.text.Html;
import android.text.Spanned;
import android.text.style.ParagraphStyle;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a */
    public static final rj.j f366456a = new mn0.i(30);

    /* renamed from: b */
    public static Spanned f366457b = null;

    public static Spanned a(String str) {
        Spanned spannedFromHtml;
        if (str == null) {
            str = "";
        }
        String strReplaceAll = Pattern.compile("\n", 2).matcher(str).replaceAll("<br/>");
        String strConcat = !strReplaceAll.startsWith("<html>") ? "<html>".concat(strReplaceAll) : strReplaceAll;
        if (!strConcat.endsWith("</html>")) {
            strConcat = strConcat.concat("</html>");
        }
        Spanned spanned = null;
        try {
            f366457b = null;
            spannedFromHtml = Html.fromHtml(strConcat, null, new k());
        } catch (Throwable unused) {
            spannedFromHtml = f366457b;
            if (spannedFromHtml == null) {
                spannedFromHtml = null;
            }
        }
        if (spannedFromHtml != null) {
            int length = spannedFromHtml.toString().length();
            if (length > 1 && spannedFromHtml.toString().endsWith("\n") && spannedFromHtml.getSpans(length, length, ParagraphStyle.class).length > 0) {
                spannedFromHtml = (Spanned) spannedFromHtml.subSequence(0, length - 1);
            }
            spanned = spannedFromHtml;
        }
        ((on0.f) f366456a).put(strReplaceAll, spanned);
        return spanned;
    }
}
