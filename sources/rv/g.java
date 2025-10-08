package rv;

import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import xk1.d0;
import xk1.i0;

/* loaded from: classes6.dex */
public class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        long j16 = ((DestroyPreloadedWebViewEvent) iEvent).f51436g.f212463a;
        i0 i0Var = i0.f424380a;
        synchronized (i0.class) {
            ConcurrentHashMap concurrentHashMap = i0.f424382c;
            m2.j("MicroMsg.Preload.TmplWebViewManager", "MultiWebView-Trace destroy " + concurrentHashMap.size() + " webView for MpStartedWebView", null);
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                d0 d0Var = (d0) ((Map.Entry) it.next()).getValue();
                d0Var.getClass();
                ah0.v.V(new com.tencent.mm.plugin.webview.core.w(d0Var));
            }
            i0.f424382c.clear();
            ConcurrentHashMap concurrentHashMap2 = i0.f424381b;
            m2.j("MicroMsg.Preload.TmplWebViewManager", "MultiWebView-Trace destroy " + concurrentHashMap2.size() + " webView for MpCachedWebView", null);
            Iterator it5 = concurrentHashMap2.entrySet().iterator();
            while (it5.hasNext()) {
                d0 d0Var2 = (d0) ((Map.Entry) it5.next()).getValue();
                d0Var2.getClass();
                ah0.v.V(new com.tencent.mm.plugin.webview.core.w(d0Var2));
            }
            i0.f424381b.clear();
        }
        return false;
    }
}
