package mh4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.PreLoadWebSearchDataEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.so;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tq4.lf;
import wq4.ja6;
import wq4.m00;
import wq4.sv3;

/* loaded from: classes9.dex */
public abstract class l2 {
    public static Intent a() {
        Intent intent = new Intent();
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        intent.putExtra("neverGetA8Key", true);
        return intent;
    }

    public static Map b(int i16, boolean z16, int i17) {
        return c(i16, z16, i17, "");
    }

    public static Map c(int i16, boolean z16, int i17, String str) {
        return d(i16, z16, i17, str, "", "", "", "", "", "", "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:245:0x0182, code lost:
    
        if (mh4.i2.d("bizUnionTopEntry").optInt("sugSwitch") == 1) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x018f, code lost:
    
        if (mh4.i2.d("bizEntry").optInt("sugSwitch") == 1) goto L237;
     */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01ce A[PHI: r10
  0x01ce: PHI (r10v4 boolean) = (r10v3 boolean), (r10v14 boolean) binds: [B:261:0x01b3, B:266:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map d(int r16, boolean r17, int r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mh4.l2.d(int, boolean, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.util.Map");
    }

    public static String e(Map map, int i16) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("file://");
        String strL = com.tencent.mm.plugin.websearch.o1.f(i16).l();
        map.put("isOpenPreload", "1");
        stringBuffer.append(strL);
        if (map.size() <= 0) {
            stringBuffer.append("/app.html");
            com.tencent.mm.plugin.websearch.o1.f(i16).getClass();
            return stringBuffer.toString();
        }
        int iH = h(false);
        String str = iH == 2 ? "app_finder.html" : iH == 3 ? "app_finder_inline.html" : "";
        if (map.containsKey("preloadForScene") && x8.O((String) map.get("preloadForScene"), 0) == 1 && !x8.K0(str)) {
            stringBuffer.append("/");
            com.tencent.mm.plugin.websearch.o1.f(i16).getClass();
            stringBuffer.append("app.html".replace("app.html", str));
            stringBuffer.append("?");
        } else {
            stringBuffer.append("/app.html?");
            com.tencent.mm.plugin.websearch.o1.f(i16).getClass();
        }
        for (Map.Entry entry : map.entrySet()) {
            stringBuffer.append((String) entry.getKey());
            stringBuffer.append("=");
            stringBuffer.append((String) entry.getValue());
            stringBuffer.append("&");
        }
        String strF = (String) map.get("sessionId");
        if (!map.containsKey("sessionId")) {
            strF = f(x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0));
            stringBuffer.append("sessionId=");
            stringBuffer.append(strF);
            stringBuffer.append("&");
        }
        if (!map.containsKey("subSessionId")) {
            stringBuffer.append("subSessionId=");
            stringBuffer.append(strF);
            stringBuffer.append("&");
        }
        stringBuffer.append("wechatVersion=");
        stringBuffer.append(lf.f366626g);
        stringBuffer.append("&");
        return stringBuffer.substring(0, stringBuffer.length() - 1);
    }

    public static final String f(int i16) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return i16 + "_" + rj.v.a(rg0.j1.b().h()) + "_" + System.currentTimeMillis();
        }
        return i16 + "_" + qy1.d.g().m() + "_" + System.currentTimeMillis();
    }

    public static m00 g() {
        m00 m00Var = new m00();
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        m00Var.f404568g = zIsTeenMode;
        if (zIsTeenMode) {
            int iD3 = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
            int i16 = 0;
            m00Var.f404565d = iD3 != 0 ? iD3 != 1 ? iD3 != 2 ? 0 : 2 : 1 : 3;
            int iOb = ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
            m00Var.f404566e = iOb != 0 ? iOb != 1 ? iOb != 2 ? 0 : 2 : 1 : 3;
            int iX7 = ((l44.a0) bv4.n0.c(l44.a0.class)).X7();
            if (iX7 == 0) {
                i16 = 3;
            } else if (iX7 == 1) {
                i16 = 1;
            } else if (iX7 == 2) {
                i16 = 2;
            }
            m00Var.f404567f = i16;
        }
        return m00Var;
    }

    public static int h(boolean z16) {
        int i16 = qy1.d.g().i("clicfg_android_finder_search_preload_webview_alone", 0, z16, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "getFinderSearchPreloadMode %d needReport:%b", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (i16 == 2) {
            String strReplace = com.tencent.mm.plugin.websearch.o1.f(0).c().replace("app.html", "app_finder.html");
            z7 z7VarA = z7.a(strReplace);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "getFinderSearchPreloadMode %s not exists", strReplace);
                return 1;
            }
        } else if (i16 == 3) {
            String strReplace2 = com.tencent.mm.plugin.websearch.o1.f(0).c().replace("app.html", "app_finder_inline.html");
            z7 z7VarA2 = z7.a(strReplace2);
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
            if (!(z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "getFinderSearchPreloadMode %s not exists", strReplace2);
                return 1;
            }
        }
        return i16;
    }

    public static sv3 i() {
        try {
            boolean zSa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439608s);
            String str = (String) rg0.j1.u().d().l(67591, null);
            if (zSa && str != null) {
                sv3 sv3Var = new sv3();
                String[] strArrSplit = str.split(",");
                sv3Var.f410224f = Integer.valueOf(strArrSplit[0]).intValue();
                sv3Var.f410227i = Integer.valueOf(strArrSplit[1]).intValue();
                sv3Var.f410223e = Integer.valueOf(strArrSplit[2]).intValue() / 1000000.0f;
                sv3Var.f410222d = Integer.valueOf(strArrSplit[3]).intValue() / 1000000.0f;
                sv3Var.f410229n = j() ? 0 : 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "lbs location is not null, %f, %f", Float.valueOf(sv3Var.f410223e), Float.valueOf(sv3Var.f410222d));
                return sv3Var;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "lbs location is null, lbsContent is null!", null);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_lbslocationnew_default_null, 0) == 1) {
                return null;
            }
            sv3 sv3Var2 = new sv3();
            sv3Var2.f410224f = 0;
            sv3Var2.f410227i = 0;
            sv3Var2.f410223e = 0.0f;
            sv3Var2.f410222d = 0.0f;
            sv3Var2.f410229n = j() ? 0 : 1;
            return sv3Var2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "lbs location is null, reason %s", e16.getMessage());
            return null;
        }
    }

    public static boolean j() {
        return (u3.j.a(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.ACCESS_FINE_LOCATION") == 0) && ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439608s);
    }

    public static boolean k() {
        int iFa = ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).fa();
        boolean z16 = iFa == 3 || iFa == 4 || iFa == 5;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "isFreeSimCard result :%b simType: %d", Boolean.valueOf(z16), Integer.valueOf(iFa));
        return z16;
    }

    public static final boolean l() {
        return ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
    }

    public static void m(Context context, String str, Intent intent, String str2, String str3, String str4, String str5, String str6) {
        if (intent == null || context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.WebSearchInnerLogic", "openNews intent is null, or context is null", null);
            return;
        }
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("ftsbizscene", 21);
        intent.putExtra("ftsQuery", str);
        if (str2 != null) {
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2);
        }
        intent.putExtra("isWebwx", str);
        intent.putExtra("ftscaneditable", false);
        intent.putExtra("key_load_js_without_delay", true);
        String strF = TextUtils.isEmpty(str5) ? f(21) : str5;
        Map mapD = d(21, false, 2, str3, str4, strF, str, String.valueOf(2), TextUtils.isEmpty(str6) ? f(21) : str6, "", "");
        if (!x8.K0("")) {
            ((HashMap) mapD).put("redPointMsgId", "");
        }
        intent.putExtra("rawUrl", e(mapD, 1));
        intent.putExtra("sessionId", strF);
        intent.putExtra("customize_status_bar_color", Color.parseColor("#F2F2F2"));
        intent.putExtra("status_bar_style", "black");
        oq4.l.j(context, "webview", ".ui.tools.fts.FTSWebViewUI", intent, null);
    }

    public static void n(String str, String str2, String str3, String str4, int i16, String str5, int i17, int i18, String str6, int i19, String str7, Map map) {
        PreLoadWebSearchDataEvent preLoadWebSearchDataEvent = new PreLoadWebSearchDataEvent();
        so soVar = preLoadWebSearchDataEvent.f51971g;
        soVar.f214108c = str4;
        soVar.f214106a = str2;
        soVar.f214107b = str3;
        soVar.f214109d = i16;
        soVar.f214110e = str;
        soVar.f214112g = str5;
        soVar.f214113h = i17;
        soVar.f214117l = i18;
        soVar.f214111f = str6;
        soVar.f214114i = i19;
        soVar.f214115j = str7;
        soVar.f214116k = map;
        preLoadWebSearchDataEvent.e();
    }

    public static void o() {
        p(0L, false, true, 0);
    }

    public static void p(long j16, boolean z16, boolean z17, int i16) {
        ((rd5.t0) rd5.t0.f344539d).k(new k2(z17, i16, z16), j16, "WebSearchThread");
    }

    public static void q(Activity activity, ja6 ja6Var, int i16) throws ClassNotFoundException {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(activity);
            return;
        }
        Intent intent = new Intent();
        try {
            intent.putExtra("key_context", ja6Var.toByteArray());
        } catch (IOException unused) {
        }
        if (ja6Var.f402223h == 100203) {
            com.tencent.mm.plugin.websearch.o1.i(activity, ".ui.video.fs.TopStoryFSVideoUI", intent, i16);
        } else {
            com.tencent.mm.plugin.websearch.o1.i(activity, ".ui.video.list.TopStoryListVideoUI", intent, i16);
        }
    }

    public static void r(Context context, ja6 ja6Var) {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            return;
        }
        Intent intent = new Intent();
        try {
            intent.putExtra("key_context", ja6Var.toByteArray());
        } catch (IOException unused) {
        }
        if (ja6Var.f402223h == 100203) {
            com.tencent.mm.plugin.websearch.o1.h(context, ".ui.video.fs.TopStoryFSVideoUI", intent);
        } else {
            com.tencent.mm.plugin.websearch.o1.h(context, ".ui.video.list.TopStoryListVideoUI", intent);
        }
    }
}
