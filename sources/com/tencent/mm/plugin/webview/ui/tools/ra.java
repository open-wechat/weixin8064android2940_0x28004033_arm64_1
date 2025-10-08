package com.tencent.mm.plugin.webview.ui.tools;

import android.webkit.DownloadListener;
import com.tencent.mm.R;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class ra implements DownloadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176675a;

    public ra(WebViewUI webViewUI) {
        this.f176675a = webViewUI;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j16) {
        boolean z16;
        boolean z17;
        Matcher matcher;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "edw onDownloadStart, url = " + str + ", mimetype = " + str4 + ", userAgent = " + str2 + ", contentDisposition = " + str3, null);
        WebViewUI webViewUI = this.f176675a;
        boolean z18 = false;
        int intExtra = webViewUI.getIntent().getIntExtra("key_download_restrict", 0);
        String stringExtra = webViewUI.getIntent().getStringExtra("key_function_id");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14596, stringExtra, Integer.valueOf(intExtra), 0);
        }
        boolean z19 = true;
        if (intExtra == 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "not allow download file : %s", str);
            return;
        }
        if (str4 == null || !str4.equalsIgnoreCase("application/vnd.android.package-archive")) {
            z16 = false;
        } else {
            z0.b(webViewUI.B1, 11154, str);
            z16 = true;
        }
        if (webViewUI.f173794t1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "onDownloadStart fail, wvPerm is null", null);
            return;
        }
        if (str4 != null) {
            webViewUI.getClass();
            boolean z26 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_webview_allow_download_file, 1) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "isAllowWebViewDownLoadFile = %b", Boolean.valueOf(z26));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onDownloadStart configOpen:%s", Boolean.valueOf(z26));
            webViewUI.getClass();
            try {
                matcher = Pattern.compile("(?i)^.*filename=\"?([^\"]+)\"?.*$").matcher(str3);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "getFileNameFromContentDisposition error " + e16.getMessage(), null);
            }
            String strGroup = (matcher.find() && matcher.groupCount() == 1) ? matcher.group(1) : null;
            boolean z27 = strGroup != null && Pattern.matches("(?i).*\\.(doc|ppt|xls|docx|pptx|xlsx|wps|dps|et|txt|pdf)$", strGroup);
            boolean zContains = ((HashSet) com.tencent.mm.plugin.webview.core.s0.f171942b).contains(str4.toLowerCase());
            if (!z26 || (!z27 && !zContains)) {
                z19 = false;
            }
            if (z19) {
                if (strGroup == null || !strGroup.endsWith(".apk")) {
                    z17 = z19;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onDownloadStart is apk", null);
                    z17 = false;
                }
                z0.b(webViewUI.B1, 18111, webViewUI.l7(), str, str4, str3, str2, Long.valueOf(j16));
                z18 = z17;
            } else {
                z18 = z19;
            }
        }
        if (!z18 && !webViewUI.f173794t1.c().f(24) && !webViewUI.A1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "onDownloadStart permission fail", null);
            tw4.u7.m(webViewUI, webViewUI.getString(R.string.l5l));
        } else if (!z16 || !((vj.w6) rg0.j1.s(vj.w6.class)).isTeenMode()) {
            com.tencent.mm.plugin.webview.modeltools.h.b(webViewUI, str, webViewUI.getString(R.string.l5m), null, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "onDownloadStart isTeenMode and can not download apk", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(webViewUI);
        }
    }
}
