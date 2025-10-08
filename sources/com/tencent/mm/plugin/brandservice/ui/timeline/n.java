package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.MutableContextWrapper;
import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.mm.plugin.webview.model.w5;
import com.tencent.mm.plugin.webview.util.WebViewControllerPreloadMrg;
import com.tencent.mm.ui.widget.MMWebView;
import vj.l9;

/* loaded from: classes6.dex */
public final class n implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88783d;

    public n(BizTestUI bizTestUI) {
        this.f88783d = bizTestUI;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        WebViewControllerPreloadMrg webViewControllerPreloadMrg = WebViewControllerPreloadMrg.f177542a;
        BizTestUI bizTestUI = this.f88783d;
        if (!webViewControllerPreloadMrg.c(bizTestUI.h)) {
            return false;
        }
        l9 l9Var = (l9) bv4.n0.c(l9.class);
        MMWebView mMWebViewA = y45.d2.a(new MutableContextWrapper(bizTestUI.getContext()));
        yb0.g2 g2Var = new yb0.g2(null, false, false, false, false, 0, false, 105, null);
        ((vi4.v0) l9Var).getClass();
        WebViewControllerPreloadMrg.a(webViewControllerPreloadMrg, bizTestUI.h, new com.tencent.mm.plugin.webview.core.c3(mMWebViewA, new w5(), g2Var, null, null), false, 0, 0, 0, false, 124, null);
        return false;
    }
}
