package com.tencent.mm.plugin.webview.ui.tools;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.WebViewSearchContentInputFooter;

/* loaded from: classes6.dex */
public class pa implements com.tencent.mm.plugin.webview.ui.tools.widget.n7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176590a;

    public pa(WebViewUI webViewUI) {
        this.f176590a = webViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public void a(WebViewSearchContentInputFooter webViewSearchContentInputFooter, String str) {
        if (webViewSearchContentInputFooter.getVisibility() == 0) {
            b(webViewSearchContentInputFooter);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public void b(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        WebViewUI webViewUI = this.f176590a;
        webViewUI.f173760g.clearMatches();
        webViewSearchContentInputFooter.c();
        webViewUI.I.d(0, 0, true);
        webViewUI.f173745J = false;
        webViewUI.f173760g.findAllAsync(webViewSearchContentInputFooter.getSearchContent());
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public void c(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(480L, 5L, 1L, false);
        this.f176590a.f173760g.findNext(false);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public void d(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        WebViewUI webViewUI = this.f176590a;
        WebViewUI.N6(webViewUI, 0);
        webViewUI.f173760g.clearMatches();
        webViewUI.I.f176916e.setText("");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public void e(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(480L, 4L, 1L, false);
        this.f176590a.f173760g.findNext(true);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        if (i16 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(480L, 6L, 1L, false);
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n7
    public void onShow() {
    }
}
