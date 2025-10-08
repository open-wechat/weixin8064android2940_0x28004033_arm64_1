package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.ui.u7;

/* loaded from: classes6.dex */
public final class a4 implements u7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewKeyboardLinearLayout f176932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n4 f176933b;

    public a4(WebViewKeyboardLinearLayout webViewKeyboardLinearLayout, n4 n4Var) {
        this.f176932a = webViewKeyboardLinearLayout;
        this.f176933b = n4Var;
    }

    @Override // com.tencent.mm.ui.u7
    public final void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewWithController", "onKeyBoardStateChange, state = " + i16, null);
        n4 n4Var = this.f176933b;
        if (i16 != -3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewWithController", "keyboard kbListener onKeyBoardStateChange", null);
            n4Var.n2(0, true);
        } else {
            int keyBoardHeight = this.f176932a.getKeyBoardHeight();
            if (keyBoardHeight > 0) {
                n4Var.n2(keyBoardHeight, true);
            }
        }
    }
}
