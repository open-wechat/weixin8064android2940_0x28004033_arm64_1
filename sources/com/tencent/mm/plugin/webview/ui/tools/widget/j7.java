package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j7 implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewSearchContentInputFooter f177193d;

    public j7(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        this.f177193d = webViewSearchContentInputFooter;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/WebViewSearchContentInputFooter$4", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = this.f177193d;
        n7 n7Var = webViewSearchContentInputFooter.f176921m;
        if (n7Var != null) {
            n7Var.onKey(view, i16, keyEvent);
        }
        if (i16 != 66 || webViewSearchContentInputFooter.f176921m == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebViewSearchContentInputFooter$4", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        Context context = view.getContext();
        if (context instanceof MMActivity) {
            ((MMActivity) context).hideVKB(webViewSearchContentInputFooter.f176916e);
        }
        webViewSearchContentInputFooter.f176921m.b(webViewSearchContentInputFooter);
        ie0.a.i(true, this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebViewSearchContentInputFooter$4", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return true;
    }
}
