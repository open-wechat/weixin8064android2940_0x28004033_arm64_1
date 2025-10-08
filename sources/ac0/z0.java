package ac0;

import com.tencent.mm.autogen.events.OnSearchSearchBoxCtrlInfoChangedEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.bn;
import wq4.gm;
import wq4.rx6;

/* loaded from: classes9.dex */
public class z0 extends com.tencent.mm.sdk.event.n {
    public z0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnSearchSearchBoxCtrlInfoChangedEvent onSearchSearchBoxCtrlInfoChangedEvent = (OnSearchSearchBoxCtrlInfoChangedEvent) iEvent;
        if (onSearchSearchBoxCtrlInfoChangedEvent.f51928g.f212429a == 0) {
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171493d = 0;
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e = null;
        } else {
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171493d = 1;
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e = new rx6();
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e.f409388d = 1L;
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e.f409389e = new gm();
            gm gmVar = ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e.f409389e;
            bn bnVar = onSearchSearchBoxCtrlInfoChangedEvent.f51928g;
            gmVar.f400033d = bnVar.f212430b;
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e.f409389e.f400034e = bnVar.f212431c;
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e.f409389e.f400035f = bnVar.f212432d;
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e.f409389e.f400036g = bnVar.f212433e;
        }
        return false;
    }
}
