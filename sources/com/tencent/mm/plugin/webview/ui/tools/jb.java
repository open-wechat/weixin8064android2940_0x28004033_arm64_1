package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class jb implements com.tencent.mm.ui.u7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174822a;

    public jb(WebViewUI webViewUI) {
        this.f174822a = webViewUI;
    }

    @Override // com.tencent.mm.ui.u7
    public void a(int i16) {
        MMEditText mMEditText;
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f174822a;
        if (webViewUI.f173800v1 && webViewUI.isPaused()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "onKeyBoardStateChange, is isPaused, state = " + i16, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onKeyBoardStateChange, state = " + i16, null);
        WebViewUI webViewUI2 = this.f174822a;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = webViewUI2.f173805x;
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUI2.C1;
        if (c3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard dispatchKeyboardStateChange controller == null", null);
        } else if (!c3Var.f171931z0.contains(Integer.valueOf(c3Var.f171913q0))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard dispatchKeyboardStateChange hasCurrentPageFinished", null);
        } else if (i16 == -3) {
            webViewUI2.F2.post(new kb(webViewUI2, webViewKeyboardLinearLayout.getKeyBoardHeight(), webViewUI2.G.getInputContainerHeight()));
        } else if (!webViewUI2.isPaused()) {
            ChatFooterPanel chatFooterPanel = webViewUI2.G.f177138h;
            if (chatFooterPanel == null || chatFooterPanel.getVisibility() == 8) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard hide dispatchKeyboardStateChange", null);
                WebViewRedesignInputFooter webViewRedesignInputFooter = webViewUI2.G;
                webViewRedesignInputFooter.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewInputFooter", "hideInputFooterOnly", null);
                View view = webViewRedesignInputFooter.f177136f;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "hideInputFooterOnly", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "hideInputFooterOnly", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                webViewRedesignInputFooter.setVisibility(8);
                String string = (webViewRedesignInputFooter.f177149v == null || (mMEditText = webViewRedesignInputFooter.f177142o) == null) ? "" : mMEditText.getText().toString();
                webViewRedesignInputFooter.f177137g = 0;
                webViewRedesignInputFooter.c(true);
                webViewRedesignInputFooter.e();
                uk4.u uVar = webViewRedesignInputFooter.f177134d;
                if (uVar != null) {
                    ((na) uVar).a(string);
                }
            } else {
                webViewUI2.F2.post(new lb(webViewUI2, webViewUI2.G.getSmilePanelHeight(), webViewUI2.G.getInputContainerHeight()));
            }
        }
        if (i16 == -3) {
            com.tencent.mm.plugin.webview.core.c3 c3Var2 = this.f174822a.C1;
            if (c3Var2 != null) {
                c3Var2.P0(1);
            }
            this.f174822a.f173752d2.h().f172899t = 1;
            int keyBoardHeight = this.f174822a.f173805x.getKeyBoardHeight();
            if (keyBoardHeight > 0) {
                WebViewUI.N6(this.f174822a, keyBoardHeight);
                this.f174822a.G.f(keyBoardHeight, true);
            }
            WebViewUI webViewUI3 = this.f174822a;
            tk4.f fVar = webViewUI3.f173807x1;
            fVar.getClass();
            sk4.e eVar = fVar.f365241g;
            if (eVar != null) {
                if (eVar.f357060b != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new sk4.c(eVar, webViewUI3));
                }
            }
            com.tencent.mm.plugin.webview.model.w5 w5Var = this.f174822a.f173752d2;
            if (w5Var.f173119n == null) {
                w5Var.f173119n = new com.tencent.mm.plugin.webview.model.c4();
            }
            com.tencent.mm.plugin.webview.model.c4 c4Var = w5Var.f173119n;
            if (c4Var.f172780e < 0 || System.currentTimeMillis() - c4Var.f172780e >= 500) {
                c4Var.f172780e = System.currentTimeMillis();
                c4Var.c(vk4.a0.f383977o);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard kbListener onKeyBoardStateChange", null);
            WebViewUI.N6(this.f174822a, 0);
            WebViewUI webViewUI4 = this.f174822a;
            sk4.e eVar2 = webViewUI4.f173807x1.f365241g;
            if (eVar2 != null) {
                if ((eVar2.f357060b != null) && eVar2.f357069k) {
                    ((rd5.t0) rd5.t0.f344539d).B(new sk4.d(eVar2, webViewUI4));
                }
            }
        }
        WebViewUI webViewUI5 = this.f174822a;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout2 = webViewUI5.f173805x;
        if (i16 == -3 && webViewUI5.f173810y0 != null && (vVar = webViewUI5.f173794t1) != null) {
            vVar.b().getClass();
        }
        this.f174822a.f173762g3 = i16;
    }
}
