package vk4;

import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import wq4.sz4;

/* loaded from: classes6.dex */
public abstract class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String a(String str, sz4 session) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(session, "session");
        if (!wk5.n0.y(str, "" + w9.a(R.string.fy9) + "", false)) {
            return str;
        }
        boolean z16 = session.f410330o;
        boolean z17 = z16;
        if (session.f410331p) {
            z17 = (z16 ? 1 : 0) | 2;
        }
        boolean z18 = z17;
        if (session.f410332q) {
            z18 = (z17 ? 1 : 0) | 4;
        }
        boolean z19 = z18;
        if (session.f410333r) {
            z19 = (z18 ? 1 : 0) | '\b';
        }
        boolean z26 = z19;
        if (session.f410334s) {
            z26 = (z19 ? 1 : 0) | 16;
        }
        int i16 = z26;
        if (session.f410336u) {
            i16 = (z26 ? 1 : 0) | 32;
        }
        String strB = b(b(b(b(b(str, "sessionid", String.valueOf(session.f410322d)), "subscene", String.valueOf(session.f410327i)), TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(session.f410326h)), "ascene", String.valueOf(session.f410328m)), "fasttmpl_type", String.valueOf(session.f410325g));
        String uid = session.f410329n;
        kotlin.jvm.internal.o.f(uid, "uid");
        return b(b(b(strB, "fasttmpl_fullversion", uid), "fasttmpl_flag", String.valueOf(i16)), "realreporttime", String.valueOf(System.currentTimeMillis()));
    }

    public static final String b(String str, String param, String value) {
        String string;
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(value, "value");
        List listB0 = wk5.n0.b0(str, new String[]{"#"}, false, 0, 6, null);
        String strConcat = (String) listB0.get(0);
        if (!wk5.n0.A(strConcat, "?", false, 2, null)) {
            strConcat = strConcat.concat("?");
        }
        if (wk5.n0.A(strConcat, param.concat("="), false, 2, null)) {
            string = g(param).f393312d.matcher(strConcat).replaceFirst(value);
            kotlin.jvm.internal.o.f(string, "replaceFirst(...)");
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strConcat);
            sb6.append(wk5.i0.l(strConcat, "?", false) ? "" : "&");
            sb6.append(param);
            sb6.append('=');
            sb6.append(value);
            string = sb6.toString();
        }
        if (listB0.size() <= 1) {
            return string;
        }
        return string + '#' + ((String) listB0.get(1));
    }

    public static final String c(String rawUrl, boolean z16) {
        kotlin.jvm.internal.o.g(rawUrl, "rawUrl");
        String strConcat = "";
        if (z16) {
            String strI0 = wk5.n0.i0(rawUrl, "#", "");
            if (strI0.length() > 0) {
                strConcat = "#".concat(strI0);
            }
        }
        return wk5.n0.r0(e(rawUrl, "sessionid", "subscene", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "ascene", "enterid", "clicktime", "fasttmpl_type", "fasttmpl_fullversion", "fasttmpl_flag", "realreporttime", "reporttime", "from"), '?', '&') + strConcat;
    }

    public static String d(String input, String param, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(input, "<this>");
        kotlin.jvm.internal.o.g(param, "param");
        if (!z16) {
            input = (String) wk5.n0.b0(input, new String[]{"#"}, false, 0, 6, null).get(0);
        }
        String pattern = "(?<=[?|&])" + param + "=.+?(?:&|$)";
        kotlin.jvm.internal.o.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(input, "input");
        String strReplaceFirst = patternCompile.matcher(input).replaceFirst("");
        kotlin.jvm.internal.o.f(strReplaceFirst, "replaceFirst(...)");
        return (!wk5.i0.l(strReplaceFirst, "&", false) || wk5.i0.m(input, "&", false, 2, null)) ? strReplaceFirst : wk5.n0.r0(strReplaceFirst, '&');
    }

    public static final String e(String str, String... param) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(param, "param");
        try {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.o.f(queryParameterNames, "getQueryParameterNames(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!ph5.z.E(param, (String) obj)) {
                    arrayList.add(obj);
                }
            }
            List<String> listB0 = ph5.n0.B0(arrayList);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listB0, 10));
            for (String str2 : listB0) {
                arrayList2.add(str2 + '=' + uri.getQueryParameter(str2));
            }
            str = uri.getScheme() + "://" + uri.getHost() + uri.getPath() + '?' + ph5.n0.e0(arrayList2, "&", null, null, 0, null, null, 62, null);
        } catch (Exception e16) {
            m2.e("String", "clearUrlParams:" + e16.getMessage() + ", " + param + ", " + str, null);
        }
        kotlin.jvm.internal.o.e(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    public static final String f(String str, String param) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(param, "param");
        wk5.m mVarA = g(param).a(str, 0);
        if (mVarA != null) {
            return ((wk5.q) mVarA).c();
        }
        return null;
    }

    public static final wk5.t g(String str) {
        oh5.g gVar = y.f384098a;
        if (((Boolean) ((oh5.n) y.f384098a).getValue()).booleanValue()) {
            return new wk5.t("(?<=" + str + "=).+?(?=&)");
        }
        return new wk5.t("(?<=(^|&|\\?)" + str + "=)[^&]*(?=&|$)");
    }

    public static final String h(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return !wk5.i0.w(str, "http", false) ? wk5.n0.y(str, "view.inews.qq.com", false) ? "https://".concat(str) : "http://".concat(str) : str;
    }

    public static final boolean i(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fxy) + '/', false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fxy) + '/', false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean j(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/mp/appmsgalbum?", false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/mp/appmsgalbum?", false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean k(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/mp/appmsg/show?", false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/mp/appmsg/show?", false)) {
                if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/showappmsg? ", false)) {
                    if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/showappmsg?", false)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean l(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/s?", false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/s?", false)) {
                if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/s/", false)) {
                    if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/s/", false)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean m(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/recweb/clientjump?", false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/recweb/clientjump?", false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean n(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + "/tp/", false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + "/tp/", false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!wk5.i0.w(str, "https://" + w9.a(R.string.fy9) + '/', false)) {
            if (!wk5.i0.w(str, "http://" + w9.a(R.string.fy9) + '/', false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean p(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return wk5.i0.w(str, "https://yuanbao.tencent.com/embed/contact/", false) || wk5.i0.w(str, "http://yuanbao.tencent.com/embed/contact/", false) || wk5.i0.w(str, "https://yb.tencent.com/wx/", false) || wk5.i0.w(str, "http://yb.tencent.com/wx/", false) || wk5.i0.w(str, "https://yuanbao.test.hunyuan.woa.com/wx/", false) || wk5.i0.w(str, "http://yuanbao.test.hunyuan.woa.com/wx/", false) || wk5.i0.w(str, "https://yuanbao.pre.hunyuan.woa.com/wx/", false) || wk5.i0.w(str, "http://yuanbao.pre.hunyuan.woa.com/wx/", false) || wk5.i0.w(str, "https://yuanbao.test.hunyuan.woa.com/embed/contact/", false) || wk5.i0.w(str, "http://yuanbao.test.hunyuan.woa.com/embed/contact/", false);
    }
}
