package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f173275d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(long j16) {
        super(0);
        this.f173275d = j16;
    }

    @Override // di5.a
    public Object invoke() {
        MMWebView mMWebView = u0.f173299b;
        if (mMWebView != null) {
            mMWebView.stopLoading();
            mMWebView.destroy();
        }
        u0.f173299b = null;
        StringBuilder sb6 = new StringBuilder("cleanPreload cost:");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis() - this.f173275d);
        sb6.append(" ms");
        m2.j("MicroMsg.WebViewPreloadRenderProcessHelper", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
