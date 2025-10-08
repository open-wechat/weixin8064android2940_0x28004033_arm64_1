package gg5;

import android.content.Context;
import java.util.regex.Matcher;

/* loaded from: classes6.dex */
public abstract class s3 {
    public static String a(Context context, int i16, String str, String str2) throws Throwable {
        String strD = b1.d(context, "xweb_error_page.html");
        if (strD == null) {
            return strD;
        }
        return strD.replaceAll("placeholder_errorCode", i16 + "").replaceAll("placeholder_description", Matcher.quoteReplacement(str)).replaceAll("placeholder_failingUrl", Matcher.quoteReplacement(str2));
    }
}
