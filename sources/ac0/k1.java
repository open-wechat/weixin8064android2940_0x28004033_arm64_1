package ac0;

import com.tencent.mm.autogen.events.WebViewShortcutCommandEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class k1 extends com.tencent.mm.sdk.event.n {
    public k1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        com.tencent.mm.plugin.webview.model.c0.f172762d = ((WebViewShortcutCommandEvent) iEvent).f52333g.f214052a.substring(11);
        return true;
    }
}
