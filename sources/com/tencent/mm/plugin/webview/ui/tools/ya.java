package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;

/* loaded from: classes6.dex */
public class ya implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f177494d;

    public ya(WebViewUI webViewUI) {
        this.f177494d = webViewUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onLongClick(android.view.View r14) {
        /*
            r13 = this;
            java.lang.String r1 = "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$33"
            java.lang.String r2 = "android/view/View$OnLongClickListener"
            java.lang.String r3 = "onLongClick"
            java.lang.String r4 = "(Landroid/view/View;)Z"
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r14)
            java.lang.Object[] r6 = r0.toArray()
            r0.clear()
            r5 = r13
            ie0.a.b(r1, r2, r3, r4, r5, r6)
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r2 = r13.f177494d
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r3 = "show_long_click_popup_menu"
            r4 = 1
            boolean r0 = r0.getBooleanExtra(r3, r4)
            if (r0 == 0) goto Lbe
            java.lang.String r3 = "MicroMsg.WebViewUI"
            r5 = 0
            com.tencent.mm.ui.widget.MMWebView r0 = r2.f173760g     // Catch: java.lang.Exception -> L37
            com.tencent.xweb.d1 r0 = r0.getHitTestResult()     // Catch: java.lang.Exception -> L37
            r6 = r0
            goto L46
        L37:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r6 = "getHitTestResult exp %s"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r6, r0)
            r6 = r5
        L46:
            if (r6 == 0) goto La9
            java.lang.String r0 = r6.f204229b
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L51
            goto La9
        L51:
            com.tencent.mm.plugin.webview.stub.v0 r0 = r2.B1     // Catch: java.lang.Exception -> L69
            java.lang.String r7 = r6.f204229b     // Catch: java.lang.Exception -> L69
            boolean r7 = r0.M5(r7)     // Catch: java.lang.Exception -> L69
            if (r7 == 0) goto L81
            com.tencent.mm.plugin.webview.stub.v0 r0 = r2.B1     // Catch: java.lang.Exception -> L67
            java.lang.String r8 = r6.f204229b     // Catch: java.lang.Exception -> L67
            int r9 = r2.h7()     // Catch: java.lang.Exception -> L67
            r0.ic(r8, r9)     // Catch: java.lang.Exception -> L67
            goto L81
        L67:
            r0 = move-exception
            goto L6b
        L69:
            r0 = move-exception
            r7 = r4
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "postBinded, handleEvents, ex = "
            r8.<init>(r9)
            java.lang.String r0 = r0.getMessage()
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r5)
        L81:
            if (r7 != 0) goto La7
            java.lang.String r0 = r6.f204229b
            android.webkit.WebSettings$RenderPriority r3 = com.tencent.mm.plugin.webview.ui.tools.WebViewUI.f173739k3
            r2.getClass()
            r3 = 2131773491(0x7f104833, float:1.9178371E38)
            java.lang.String r3 = is4.a.r(r2, r3)
            r5 = 2131773480(0x7f104828, float:1.9178349E38)
            java.lang.String r5 = is4.a.r(r2, r5)
            java.lang.String[] r3 = new java.lang.String[]{r3, r5}
            com.tencent.mm.plugin.webview.ui.tools.ab r5 = new com.tencent.mm.plugin.webview.ui.tools.ab
            r5.<init>(r2, r0)
            java.lang.String r6 = ""
            tw4.e1.g(r2, r0, r3, r6, r5)
            goto Laf
        La7:
            r4 = r7
            goto Laf
        La9:
            java.lang.String r0 = "hittestresult getExtra is null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r5)
            r4 = 0
        Laf:
            java.lang.String r9 = "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$33"
            java.lang.String r10 = "android/view/View$OnLongClickListener"
            java.lang.String r11 = "onLongClick"
            java.lang.String r12 = "(Landroid/view/View;)Z"
            r7 = r4
            r8 = r13
            ie0.a.i(r7, r8, r9, r10, r11, r12)
            return r4
        Lbe:
            java.lang.String r9 = "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$33"
            java.lang.String r10 = "android/view/View$OnLongClickListener"
            java.lang.String r11 = "onLongClick"
            java.lang.String r12 = "(Landroid/view/View;)Z"
            r7 = 1
            r8 = r13
            ie0.a.i(r7, r8, r9, r10, r11, r12)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.ya.onLongClick(android.view.View):boolean");
    }
}
