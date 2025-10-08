package ac0;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.util.WebViewControllerPreloadMrg;
import com.tencent.mm.sdk.event.IEvent;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean z16;
        DestroyPreloadedWebViewEvent destroyPreloadedWebViewEvent = (DestroyPreloadedWebViewEvent) iEvent;
        ik4.f0 f0Var = ik4.f0.f270625a;
        synchronized (ik4.f0.class) {
            ah0.v.V(ik4.b0.f270617d);
        }
        boolean z17 = ProcessDeepBackgroundOwner.INSTANCE.isBackground() || AppDeepBackgroundOwner.INSTANCE.isBackground();
        boolean z18 = destroyPreloadedWebViewEvent.f51436g.f212464b;
        if (z17 || !z18) {
            ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174148c;
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                c3 c3Var = (c3) ((SoftReference) entry.getValue()).get();
                if (c3Var != null && (z16 = c3Var.K) && z16) {
                    c3Var.y1();
                }
            }
            concurrentHashMap.clear();
        }
        if (z17) {
            WebViewControllerPreloadMrg.f177542a.b();
        }
        return false;
    }
}
