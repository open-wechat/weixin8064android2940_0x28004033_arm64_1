package o21;

import com.luggage.desensitization.DesensitizationJni;
import com.tencent.mm.sdk.platformtools.m2;
import eo.q;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* loaded from: classes8.dex */
public abstract class a {
    public static String a(String str) {
        String strA = "";
        if (!q.b("appbrand")) {
            m2.e("MicroMsg.DesensitizationUtil", "appbrand delivery is not installed", null);
            return "";
        }
        try {
            str = URLDecoder.decode(str);
        } catch (Exception unused) {
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return "";
        }
        String strSubstring = str.substring(iIndexOf + 1);
        DesensitizationJni desensitizationJni = eb.a.f220045a;
        if (strSubstring != null && !strSubstring.isEmpty()) {
            strA = eb.a.f220045a.a(strSubstring, 1, 2);
        }
        return URLEncoder.encode(strA);
    }

    public static String b(String str) {
        String strA = "";
        if (!q.b("appbrand")) {
            m2.e("MicroMsg.DesensitizationUtil", "appbrand delivery is not installed", null);
            return "";
        }
        try {
            str = URLDecoder.decode(str);
        } catch (Exception unused) {
        }
        DesensitizationJni desensitizationJni = eb.a.f220045a;
        try {
            int iIndexOf = str.indexOf(63);
            if (iIndexOf >= 0) {
                int i16 = iIndexOf + 1;
                String strSubstring = str.substring(i16);
                if (strSubstring != null && !strSubstring.isEmpty()) {
                    strA = eb.a.f220045a.a(strSubstring, 1, 2);
                }
                str = str.substring(0, i16) + strA;
            }
        } catch (Exception unused2) {
        }
        return URLEncoder.encode(str);
    }
}
