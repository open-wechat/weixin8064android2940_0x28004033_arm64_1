package com.tencent.mm.plugin.webview.modeltools;

import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import y45.d2;

/* loaded from: classes6.dex */
public final class s0 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f173291d;

    public s0(long j16) {
        this.f173291d = j16;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        StringBuilder sb6 = new StringBuilder("preload actually delay ");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis() - this.f173291d);
        sb6.append(" ms");
        m2.j("MicroMsg.WebViewPreloadRenderProcessHelper", sb6.toString(), null);
        u0 u0Var = u0.f173298a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (u0.f173299b == null) {
            MMWebView mMWebViewA = d2.a(a3.f181960a);
            u0.f173299b = mMWebViewA;
            mMWebViewA.loadUrl("about:blank");
        }
        m2.j("MicroMsg.WebViewPreloadRenderProcessHelper", "preload cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
        return false;
    }
}
