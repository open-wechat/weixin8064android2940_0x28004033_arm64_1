package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class h7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewSearchContentInputFooter f177095d;

    public h7(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        this.f177095d = webViewSearchContentInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/WebViewSearchContentInputFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = this.f177095d;
        n7 n7Var = webViewSearchContentInputFooter.f176921m;
        if (n7Var != null) {
            n7Var.c(webViewSearchContentInputFooter);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebViewSearchContentInputFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
