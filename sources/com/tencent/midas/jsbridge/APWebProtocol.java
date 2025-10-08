package com.tencent.midas.jsbridge;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.JsResult;
import android.webkit.WebView;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.midas.data.APPluginDataInterface;
import com.tencent.midas.data.APPluginReportManager;
import com.tencent.midas.plugin.APPluginUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class APWebProtocol {
    public static String URL_KEY_HEAD_CONTROL = "midasheader";
    public static String URL_KEY_HEAD_TITLE = "midastitle";
    public static String WEBACTION_CLOSE = "closeWeb";
    public static String WEBACTION_GETCGIEXTEND = "getCgiExtend";
    public static String WEBACTION_HEAD = "setHead";

    public static void AnalyzeWebEntry(Activity activity, Object obj, IAPWebPage iAPWebPage, String str) throws JSONException, UnsupportedEncodingException {
        HashMap<String, String> mapUrl2Map = APPluginUtils.url2Map(str);
        mapUrl2Map.get(WxaLiteAppInfo.KEY_PAGE);
        String str2 = mapUrl2Map.get("action");
        mapUrl2Map.get("saveNumber");
        mapUrl2Map.get("saveType");
        String str3 = mapUrl2Map.get("callback");
        if (WEBACTION_GETCGIEXTEND.equals(str2)) {
            String reserv = APPluginDataInterface.singleton().getReserv();
            APLog.d("APWebResultPage", "sendCgiExtends() callback=" + str3 + ", extendStr=" + reserv);
            if (!TextUtils.isEmpty(reserv)) {
                try {
                    reserv = URLEncoder.encode(reserv, rv.f32703b);
                } catch (Exception unused) {
                }
            }
            H5CallBack(obj, str3, reserv);
            return;
        }
        if (!WEBACTION_CLOSE.equals(str2)) {
            if (WEBACTION_HEAD.equals(str2)) {
                try {
                    iAPWebPage.initHead(activity, mapUrl2Map.get(URL_KEY_HEAD_CONTROL), mapUrl2Map.get(URL_KEY_HEAD_TITLE));
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            return;
        }
        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_WEBCLOSE, "", "");
        APMidasResponse aPMidasResponse = new APMidasResponse();
        aPMidasResponse.resultCode = 100;
        aPMidasResponse.resultMsg = "\u5173\u95ed";
        APMidasPayHelper.midasCallBack(aPMidasResponse);
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void H5CallBack(java.lang.Object r4, java.lang.String r5, java.lang.String r6) throws org.json.JSONException {
        /*
            r0 = 0
            org.json.JSONTokener r1 = new org.json.JSONTokener     // Catch: java.lang.Throwable -> L19
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L19
            java.lang.Object r1 = r1.nextValue()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto Ld
            goto L19
        Ld:
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Throwable -> L19
            r3 = 1
            if (r2 == 0) goto L14
        L12:
            r0 = r3
            goto L19
        L14:
            boolean r1 = r1 instanceof org.json.JSONArray     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L19
            goto L12
        L19:
            if (r0 == 0) goto L26
            java.lang.String r0 = "typeof window[\"%s\"]==='function' && window[\"%s\"](%s);"
            java.lang.Object[] r6 = new java.lang.Object[]{r5, r5, r6}     // Catch: java.lang.Exception -> L68
            java.lang.String r6 = java.lang.String.format(r0, r6)     // Catch: java.lang.Exception -> L68
            goto L30
        L26:
            java.lang.String r0 = "typeof window[\"%s\"]==='function' && window[\"%s\"](\"%s\");"
            java.lang.Object[] r6 = new java.lang.Object[]{r5, r5, r6}     // Catch: java.lang.Exception -> L68
            java.lang.String r6 = java.lang.String.format(r0, r6)     // Catch: java.lang.Exception -> L68
        L30:
            java.lang.String r0 = "callback"
            com.tencent.midas.comm.APLog.i(r0, r5)     // Catch: java.lang.Exception -> L68
            java.lang.String r5 = "cb"
            com.tencent.midas.comm.APLog.i(r5, r6)     // Catch: java.lang.Exception -> L68
            boolean r5 = r4 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L68
            java.lang.String r0 = "javascript:"
            if (r5 == 0) goto L52
            android.webkit.WebView r4 = (android.webkit.WebView) r4     // Catch: java.lang.Exception -> L68
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L68
            r5.<init>(r0)     // Catch: java.lang.Exception -> L68
            r5.append(r6)     // Catch: java.lang.Exception -> L68
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L68
            r4.loadUrl(r5)     // Catch: java.lang.Exception -> L68
            goto L80
        L52:
            boolean r5 = r4 instanceof com.tencent.smtt.sdk.WebView     // Catch: java.lang.Exception -> L68
            if (r5 == 0) goto L80
            com.tencent.smtt.sdk.WebView r4 = (com.tencent.smtt.sdk.WebView) r4     // Catch: java.lang.Exception -> L68
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L68
            r5.<init>(r0)     // Catch: java.lang.Exception -> L68
            r5.append(r6)     // Catch: java.lang.Exception -> L68
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L68
            r4.loadUrl(r5)     // Catch: java.lang.Exception -> L68
            goto L80
        L68:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "H5CallBack() ex = "
            r5.<init>(r6)
            java.lang.String r4 = r4.toString()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "H5CallBack"
            com.tencent.midas.comm.APLog.d(r5, r4)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.jsbridge.APWebProtocol.H5CallBack(java.lang.Object, java.lang.String, java.lang.String):void");
    }

    public static boolean hookH5Method(Activity activity, WebView webView, String str, String str2, JsResult jsResult, IAPWebViewCallback iAPWebViewCallback) {
        if (TextUtils.isEmpty(str2) || !str2.startsWith("http://unipay.sdk.android/?")) {
            return false;
        }
        iAPWebViewCallback.WebChromeClientJsAlert(webView, str, str2, jsResult);
        return true;
    }

    public static boolean hookH5Method(Activity activity, com.tencent.smtt.sdk.WebView webView, String str, String str2, com.tencent.smtt.export.external.interfaces.JsResult jsResult, IAPX5WebViewCallback iAPX5WebViewCallback) {
        if (TextUtils.isEmpty(str2) || !str2.startsWith("http://unipay.sdk.android/?")) {
            return false;
        }
        iAPX5WebViewCallback.WebChromeClientJsAlert(webView, str, str2, jsResult);
        return true;
    }
}
