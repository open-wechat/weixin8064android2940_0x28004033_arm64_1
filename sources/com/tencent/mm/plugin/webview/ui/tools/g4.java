package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f174693d;

    /* renamed from: e */
    public final /* synthetic */ String f174694e;

    /* renamed from: f */
    public final /* synthetic */ String f174695f;

    /* renamed from: g */
    public final /* synthetic */ String f174696g;

    /* renamed from: h */
    public final /* synthetic */ String f174697h;

    /* renamed from: i */
    public final /* synthetic */ String f174698i;

    /* renamed from: m */
    public final /* synthetic */ String f174699m;

    /* renamed from: n */
    public final /* synthetic */ int f174700n;

    /* renamed from: o */
    public final /* synthetic */ WebViewDownloadUI f174701o;

    public g4(WebViewDownloadUI webViewDownloadUI, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16) {
        this.f174701o = webViewDownloadUI;
        this.f174693d = str;
        this.f174694e = str2;
        this.f174695f = str3;
        this.f174696g = str4;
        this.f174697h = str5;
        this.f174698i = str6;
        this.f174699m = str7;
        this.f174700n = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewDownloadUI webViewDownloadUI = this.f174701o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "downloadOpBtn.onClick state=%s", webViewDownloadUI.f173708w);
        webViewDownloadUI.getClass();
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        if (zIsTeenMode) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(webViewDownloadUI);
        }
        if (!(!zIsTeenMode)) {
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (webViewDownloadUI.f173708w.ordinal() != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewDownloadUI", "downloadOpBtn.onClick unexpected download state", null);
        } else if (!com.tencent.mm.sdk.platformtools.w4.s(webViewDownloadUI.B)) {
            co.a.makeText(webViewDownloadUI.B, webViewDownloadUI.getString(R.string.fm1), 0).show();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "startDownload fail, network not ready", null);
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        } else if (com.tencent.mm.sdk.platformtools.w4.y(webViewDownloadUI.B)) {
            WebViewDownloadUI webViewDownloadUI2 = this.f174701o;
            WebViewDownloadUI.K6(webViewDownloadUI2, this.f174693d, this.f174694e, this.f174695f, this.f174696g, this.f174697h, this.f174698i, this.f174699m, webViewDownloadUI2.F, this.f174700n);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f174696g, 4, this.f174698i, this.f174693d, Integer.valueOf(webViewDownloadUI.E));
            WebViewDownloadUI webViewDownloadUI3 = this.f174701o;
            tw4.e1.C(webViewDownloadUI3, webViewDownloadUI3.getString(R.string.l5x), webViewDownloadUI.getString(R.string.l5y), webViewDownloadUI.getString(R.string.l5q), webViewDownloadUI.getString(R.string.sg), false, new e4(this), new f4(this), R.color.aaq);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
