package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class ob implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176574d;

    public ob(WebViewUI webViewUI) {
        this.f176574d = webViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI$49", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewUI webViewUI = this.f176574d;
        if (!webViewUI.W1 && !webViewUI.X1 && !webViewUI.isFinishing()) {
            com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUI.C1;
            if (c3Var != null) {
                c3Var.V0(c3Var.i(), true, 8);
            }
            View view2 = webViewUI.K1;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "refresh", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "refresh", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.webview.model.s5.a(webViewUI.t7(), 4);
        }
        webViewUI.I8();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$49", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
