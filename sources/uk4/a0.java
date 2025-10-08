package uk4;

import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewSmileyPanel;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewSmileyPanel f373913d;

    public a0(WebViewSmileyPanel webViewSmileyPanel) {
        this.f373913d = webViewSmileyPanel;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewSmileyPanel webViewSmileyPanel = this.f373913d;
        webViewSmileyPanel.onPageSelected(webViewSmileyPanel.f177167i.getCurrentItem());
    }
}
