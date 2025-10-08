package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import com.tencent.mm.ui.u7;

/* loaded from: classes6.dex */
public class l0 implements u7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172519a;

    public l0(e0 e0Var) {
        this.f172519a = e0Var;
    }

    @Override // com.tencent.mm.ui.u7
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "onKeyBoardStateChange, state = " + i16, null);
        e0 e0Var = this.f172519a;
        if (!e0Var.U) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "background ignored", null);
            return;
        }
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = e0Var.f172157u;
        com.tencent.mm.sdk.platformtools.q3 q3Var = e0Var.M;
        if (i16 == -3) {
            q3Var.post(new n0(e0Var, webViewKeyboardLinearLayout.getKeyBoardHeight()));
        } else {
            q3Var.post(new p0(e0Var));
        }
        if (i16 != -3) {
            e0Var.r(0);
            return;
        }
        WebViewInputFooter webViewInputFooter = e0Var.f172159v;
        if (webViewInputFooter != null && webViewInputFooter.getVisibility() == 0) {
            WebViewInputFooter webViewInputFooter2 = e0Var.f172159v;
            if (webViewInputFooter2.f177131s) {
                webViewInputFooter2.setVisibility(8);
            }
            webViewInputFooter2.f177122g = 0;
            webViewInputFooter2.b();
        }
        e0Var.r(e0Var.f172157u.getKeyBoardHeight());
    }
}
