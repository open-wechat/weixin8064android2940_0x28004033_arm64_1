package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f174752d;

    /* renamed from: e */
    public final /* synthetic */ String f174753e;

    /* renamed from: f */
    public final /* synthetic */ String f174754f;

    /* renamed from: g */
    public final /* synthetic */ WebViewDownloadUI f174755g;

    public h4(WebViewDownloadUI webViewDownloadUI, String str, String str2, String str3) {
        this.f174755g = webViewDownloadUI;
        this.f174752d = str;
        this.f174753e = str2;
        this.f174754f = str3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewDownloadUI webViewDownloadUI = this.f174755g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "doCancelDownloadTask, downloadId = %d, state=%s", Long.valueOf(webViewDownloadUI.f173709x), webViewDownloadUI.f173708w);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f174752d, 3, this.f174753e, this.f174754f, Integer.valueOf(webViewDownloadUI.E));
        if (webViewDownloadUI.f173709x <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewDownloadUI", "doCancelDownloadTask fail, unexpected branch! ", null);
            co.a.makeText(webViewDownloadUI.getContext(), webViewDownloadUI.getString(R.string.l5s), 1).show();
        } else {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            int iT = com.tencent.mm.plugin.downloader.model.r0.i().t(webViewDownloadUI.f173709x);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "doCancelDownloadTask, ret = %d", Integer.valueOf(iT));
            if (iT > 0) {
                co.a.makeText(webViewDownloadUI.getContext(), webViewDownloadUI.getString(R.string.l5t), 1).show();
                webViewDownloadUI.L6();
            } else {
                co.a.makeText(webViewDownloadUI.getContext(), webViewDownloadUI.getString(R.string.l5s), 1).show();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
