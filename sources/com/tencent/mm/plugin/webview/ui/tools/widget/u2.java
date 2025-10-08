package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class u2 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t3 f177402h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(t3 t3Var, long j16, String str) {
        super(j16, str);
        this.f177402h = t3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        MMWebView mMWebView = this.f177402h.f177369b;
        return mMWebView == null ? "" : mMWebView.getUrl();
    }
}
