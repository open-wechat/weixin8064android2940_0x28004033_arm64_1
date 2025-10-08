package pn3;

import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class f extends com.tencent.mm.sdk.event.n {
    public f() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        long j16 = ((DestroyPreloadedWebViewEvent) iEvent).f51436g.f212463a;
        an3.z zVar = an3.z.f4722a;
        synchronized (an3.z.class) {
            if (an3.z.f4723b != null) {
                m2.j("MicroMsg.BoxWebViewPreloadManager", "MultiWebView-Trace destroy 1 webView for ScannerWebView", null);
                BoxWebView boxWebView = an3.z.f4723b;
                if (boxWebView != null) {
                    boxWebView.destroy();
                }
                an3.z.f4723b = null;
            }
        }
        return false;
    }
}
