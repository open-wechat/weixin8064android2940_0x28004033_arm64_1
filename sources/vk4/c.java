package vk4;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ph5.c1;
import rg0.j1;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public static final c f383985a = new c();

    /* renamed from: b */
    public static final ConcurrentHashMap f383986b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f383987c = new ConcurrentHashMap();

    public static String b(c cVar, String url, boolean z16, int i16, Object obj) {
        String string;
        int iHashCode = 0;
        boolean z17 = (i16 & 2) != 0 ? false : z16;
        cVar.getClass();
        kotlin.jvm.internal.o.g(url, "url");
        String strM0 = wk5.n0.m0(url, "#", url);
        String[] strArr = {"from", "isappinstalled", "pass_ticket", "exportKey"};
        try {
            Uri uri = Uri.parse(strM0);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.o.f(queryParameterNames, "getQueryParameterNames(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : queryParameterNames) {
                if (!ph5.z.E(strArr, (String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            List<String> listB0 = ph5.n0.B0(arrayList);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listB0, 10));
            for (String str : listB0) {
                arrayList2.add(str + '=' + uri.getQueryParameter(str));
            }
            strM0 = uri.getScheme() + "://" + uri.getHost() + uri.getPath() + '?' + ph5.n0.e0(arrayList2, "&", null, null, 0, null, null, 62, null);
        } catch (Exception e16) {
            m2.e("String", "clearUrlParams:" + e16.getMessage() + ", " + strArr + ", " + strM0, null);
        }
        kotlin.jvm.internal.o.e(strM0, "null cannot be cast to non-null type kotlin.String");
        String str2 = strM0 + '-' + z17;
        synchronized (c.class) {
            ConcurrentHashMap concurrentHashMap = f383986b;
            if (concurrentHashMap.containsKey(str2)) {
                string = (String) c1.g(concurrentHashMap, str2);
            } else {
                String str3 = "unknow";
                try {
                    String host = Uri.parse(!wk5.i0.w(strM0, "http", false) ? wk5.n0.y(strM0, "view.inews.qq.com", false) ? "https://".concat(strM0) : "http://".concat(strM0) : strM0).getHost();
                    if (host != null) {
                        str3 = host;
                    }
                } catch (Exception unused) {
                }
                String str4 = "_domain_" + str3.hashCode();
                StringBuilder sb6 = new StringBuilder("");
                String[] strArr2 = {"__biz", "mid", "idx"};
                int i17 = 0;
                while (true) {
                    if (i17 < 3) {
                        String param = strArr2[i17];
                        kotlin.jvm.internal.o.g(param, "param");
                        String pattern = "(?<=" + param + "=).+?(?=&)";
                        kotlin.jvm.internal.o.g(pattern, "pattern");
                        Pattern patternCompile = Pattern.compile(pattern);
                        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                        Matcher matcher = patternCompile.matcher(strM0);
                        kotlin.jvm.internal.o.f(matcher, "matcher(...)");
                        wk5.m mVarA = wk5.u.a(matcher, 0, strM0);
                        String strC = mVarA != null ? ((wk5.q) mVarA).c() : null;
                        if (strC == null) {
                            String[] strArr3 = {"sessionid", "subscene", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "ascene", "enterid", "clicktime", "fasttmpl_type", "fasttmpl_fullversion", "fasttmpl_flag", "realreporttime", "reporttime"};
                            String strA = strM0;
                            for (int i18 = 0; i18 < 11; i18++) {
                                strA = f383985a.a(strA, strArr3[i18], false);
                            }
                            String url2 = wk5.n0.r0(strA, '?', '&');
                            kotlin.jvm.internal.o.g(url2, "url");
                            r4 r4VarI = r4.I("mpRelateData_" + (a3.q() ? j1.b().h() : rg0.m.i()), 2, null);
                            kotlin.jvm.internal.o.f(r4VarI, "getMMKV(...)");
                            string = r4VarI.t("short_url_".concat(url2), "");
                            kotlin.jvm.internal.o.f(string, "decodeString(...)");
                            if (x8.K0(string)) {
                                try {
                                    iHashCode = Uri.parse(url2).toString().hashCode();
                                } catch (Exception e17) {
                                    m2.n("hashUrl", e17, "hash url %s", url2);
                                }
                                int iHashCode2 = ("not_matched_" + iHashCode).hashCode();
                                wk5.a.a(16);
                                string = Integer.toString(iHashCode2, 16);
                                kotlin.jvm.internal.o.f(string, "toString(...)");
                                if (z17) {
                                    ConcurrentHashMap concurrentHashMap2 = f383987c;
                                    if (!concurrentHashMap2.containsKey(str4)) {
                                        concurrentHashMap2.put(str4, new ConcurrentLinkedDeque());
                                    }
                                    Object obj3 = concurrentHashMap2.get(str4);
                                    kotlin.jvm.internal.o.d(obj3);
                                    ((ConcurrentLinkedDeque) obj3).add(str2);
                                    f383986b.put(str2, string);
                                }
                            } else {
                                f383986b.put(strM0, string);
                            }
                        } else {
                            if (param.equals("idx")) {
                                sb6.append(param + '=' + strC);
                            } else {
                                sb6.append(param + '=' + strC + '|');
                            }
                            i17++;
                        }
                    } else {
                        string = sb6.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        ConcurrentHashMap concurrentHashMap3 = f383987c;
                        if (!concurrentHashMap3.containsKey(str4)) {
                            concurrentHashMap3.put(str4, new ConcurrentLinkedDeque());
                        }
                        Object obj4 = concurrentHashMap3.get(str4);
                        kotlin.jvm.internal.o.d(obj4);
                        ((ConcurrentLinkedDeque) obj4).add(str2);
                        f383986b.put(str2, string);
                    }
                }
            }
        }
        return string;
    }

    public final String a(String input, String param, boolean z16) {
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

    public final String c(String str) {
        if (str == null || wk5.n0.K(str)) {
            return "";
        }
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        if ((uVar != null && ((rj1.f0) uVar).n(str)) && wk5.n0.y(str, "__biz", true) && wk5.n0.y(str, "mid", true) && wk5.n0.y(str, "idx", true)) {
            return b(this, str, false, 2, null);
        }
        char[] cArr = z2.f182641a;
        String strB = z2.b(str.getBytes());
        kotlin.jvm.internal.o.d(strB);
        return strB;
    }
}
