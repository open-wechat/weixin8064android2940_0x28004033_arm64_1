package bd1;

import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import com.tencent.mm.plugin.appbrand.utils.html.CustomURLSpan;

/* loaded from: classes12.dex */
public abstract class d {
    public static CharSequence a(String str, boolean z16, c cVar) {
        Spanned spannedFromHtml = Html.fromHtml(str, new a(), new b(cVar, z16));
        if (!(spannedFromHtml instanceof Spannable)) {
            return spannedFromHtml;
        }
        Spannable spannable = (Spannable) spannedFromHtml;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        for (URLSpan uRLSpan : uRLSpanArr) {
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new CustomURLSpan(uRLSpan.getURL(), cVar, z16), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 34);
        }
        return spannableStringBuilder;
    }
}
