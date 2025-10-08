package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class m extends com.tencent.mm.plugin.webview.core.g3 {

    /* renamed from: b, reason: collision with root package name */
    public final k f177229b;

    /* renamed from: c, reason: collision with root package name */
    public final l f177230c;

    public m(WeakReference commWebView) {
        kotlin.jvm.internal.o.g(commWebView, "commWebView");
        this.f177229b = new k(commWebView);
        this.f177230c = new l(commWebView);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.n1 b() {
        return this.f177229b;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.d3 d() {
        return this.f177230c;
    }
}
