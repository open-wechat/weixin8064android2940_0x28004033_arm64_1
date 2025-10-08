package ec0;

import android.net.Uri;
import android.webkit.URLUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class i {
    public static String a(String str) {
        if (x8.K0(str)) {
            return "";
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("wechat_pkgid");
            return queryParameter == null ? "" : queryParameter;
        } catch (UnsupportedOperationException e16) {
            m2.e("MicroMsg.WepkgUtilities", e16.getMessage(), null);
            return "";
        }
    }

    public static String b(String str) {
        if (x8.K0(str) || !URLUtil.isNetworkUrl(str)) {
            return "";
        }
        try {
            String strReplaceFirst = str.replaceFirst(Uri.parse(str).getScheme() + "://", "");
            return strReplaceFirst.contains("?") ? strReplaceFirst.substring(0, strReplaceFirst.indexOf("?")) : strReplaceFirst;
        } catch (Exception unused) {
            return str;
        }
    }
}
