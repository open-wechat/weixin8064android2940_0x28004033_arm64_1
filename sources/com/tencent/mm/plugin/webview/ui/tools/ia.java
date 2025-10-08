package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.webkit.ValueCallback;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class ia implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174791a;

    public ia(WebViewUI webViewUI) {
        this.f174791a = webViewUI;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) throws Resources.NotFoundException {
        String str = (String) obj;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        WebViewUI webViewUI = this.f174791a;
        int color = webViewUI.getResources().getColor(R.color.aak);
        String str2 = "";
        if (WebViewUI.f173743o3.matcher(str).matches()) {
            String[] strArrSplit = str.replaceAll("\"", "").replaceFirst("rgba", "").replaceFirst("\\(", "").replaceFirst("\\)", "").split(",");
            if (strArrSplit.length != 4) {
                return;
            }
            try {
                String str3 = strArrSplit[0];
                if (str3 == null) {
                    str3 = "";
                }
                int iO = com.tencent.mm.sdk.platformtools.x8.O(str3.trim(), 0);
                String str4 = strArrSplit[1];
                if (str4 == null) {
                    str4 = "";
                }
                int iO2 = com.tencent.mm.sdk.platformtools.x8.O(str4.trim(), 0);
                String str5 = strArrSplit[2];
                if (str5 == null) {
                    str5 = "";
                }
                int iO3 = com.tencent.mm.sdk.platformtools.x8.O(str5.trim(), 0);
                String str6 = strArrSplit[3];
                if (str6 != null) {
                    str2 = str6;
                }
                color = Color.argb(com.tencent.mm.sdk.platformtools.x8.O(str2.trim(), 0), iO, iO2, iO3);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "handle bgColor from html, bgColor = %s, exception = %s", str, e16);
                return;
            }
        } else if (WebViewUI.f173744p3.matcher(str).matches()) {
            String[] strArrSplit2 = str.replaceAll("\"", "").replaceFirst("rgb", "").replaceFirst("\\(", "").replaceFirst("\\)", "").split(",");
            if (strArrSplit2.length != 3) {
                return;
            }
            try {
                String str7 = strArrSplit2[0];
                if (str7 == null) {
                    str7 = "";
                }
                int iO4 = com.tencent.mm.sdk.platformtools.x8.O(str7.trim(), 0);
                String str8 = strArrSplit2[1];
                if (str8 == null) {
                    str8 = "";
                }
                int iO5 = com.tencent.mm.sdk.platformtools.x8.O(str8.trim(), 0);
                String str9 = strArrSplit2[2];
                if (str9 != null) {
                    str2 = str9;
                }
                color = Color.argb(255, iO4, iO5, com.tencent.mm.sdk.platformtools.x8.O(str2.trim(), 0));
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "handle bgColor from html, bgColor = %s, exception = %s", str, e17);
                return;
            }
        }
        View view = webViewUI.P2.f175593m;
        if (view != null) {
            view.setBackgroundColor(color);
        }
    }
}
