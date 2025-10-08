package qj4;

import android.net.Uri;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.plugin.webview.luggage.util.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URI;
import java.net.URISyntaxException;

/* loaded from: classes6.dex */
public abstract class b {
    public static String a(String str) {
        Uri uri = Uri.parse(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(uri.getScheme());
        sb6.append("://");
        sb6.append(uri.getHost());
        sb6.append(":");
        sb6.append(uri.getPort());
        if (x8.L0(uri.getPathSegments())) {
            sb6.append("/");
        } else {
            for (String str2 : uri.getPathSegments()) {
                sb6.append("/");
                sb6.append(str2);
            }
        }
        if (!x8.K0(uri.getQuery())) {
            sb6.append("?");
            sb6.append(uri.getQuery());
        }
        if (!x8.K0(uri.getFragment())) {
            sb6.append("#");
            sb6.append(uri.getFragment());
        }
        if (str.endsWith("/")) {
            sb6.append("/");
        }
        return sb6.toString();
    }

    public static String b(String str) {
        String strD = d(str);
        if (x8.K0(strD)) {
            m2.e("MicroMsg.WebViewCacheUtils", "evaluateResURLWithScheme, original url is invalid = %s", str);
            return null;
        }
        Uri uri = Uri.parse(strD);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(uri.getScheme());
        sb6.append("://");
        sb6.append(uri.getHost());
        sb6.append(":");
        sb6.append(uri.getPort());
        if (!x8.L0(uri.getPathSegments())) {
            for (String str2 : uri.getPathSegments()) {
                sb6.append("/");
                if (str2 == null) {
                    str2 = "";
                }
                sb6.append(str2);
            }
        }
        if (str.endsWith("/")) {
            sb6.append("/");
        }
        return sb6.toString();
    }

    public static String c(String str) {
        String strD = d(str);
        if (x8.K0(strD)) {
            return null;
        }
        return Uri.parse(strD).getHost();
    }

    public static String d(String str) {
        String str2;
        String str3;
        if (!g.d(str)) {
            return null;
        }
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            String str4 = "";
            if (scheme == null) {
                scheme = "";
            }
            String lowerCase = scheme.toLowerCase();
            String host = uri.getHost();
            if (host == null) {
                host = "";
            }
            String lowerCase2 = host.toLowerCase();
            if (x8.K0(lowerCase2)) {
                return null;
            }
            int port = uri.getPort() == -1 ? lowerCase.equalsIgnoreCase("http") ? 80 : h1.CTRL_INDEX : uri.getPort();
            if (x8.K0(uri.getQuery())) {
                str2 = "";
            } else {
                str2 = "?" + uri.getQuery();
            }
            if (x8.K0(uri.getFragment())) {
                str3 = "";
            } else {
                str3 = "#" + uri.getFragment();
            }
            String path = uri.getPath();
            if (path != null) {
                str4 = path;
            }
            String strConcat = lowerCase + "://" + lowerCase2 + ":" + port + "/" + str4 + str2 + str3;
            if (strConcat.endsWith("/")) {
                strConcat = strConcat.concat("/");
            }
            return a(strConcat);
        } catch (URISyntaxException e16) {
            m2.e("MicroMsg.WebViewCacheUtils", "getFormattedHttpURL URISyntaxException : %s", e16.getMessage());
            return str;
        } catch (Exception e17) {
            m2.e("MicroMsg.WebViewCacheUtils", "getFormattedHttpURL normal : %s", e17.getMessage());
            return str;
        }
    }
}
