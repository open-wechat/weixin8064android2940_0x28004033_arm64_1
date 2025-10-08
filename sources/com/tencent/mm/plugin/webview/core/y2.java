package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMWebView f171992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(MMWebView mMWebView) {
        super(0);
        this.f171992d = mMWebView;
    }

    @Override // di5.a
    public Object invoke() {
        MMWebView mMWebView = this.f171992d;
        return new com.tencent.mm.plugin.webview.ui.tools.t(mMWebView.getActivityContextIfHas(), mMWebView);
    }
}
