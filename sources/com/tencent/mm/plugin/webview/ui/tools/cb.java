package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class cb implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f173999d;

    public cb(WebViewUI webViewUI) {
        this.f173999d = webViewUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI$37", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        WebViewUI webViewUI = this.f173999d;
        if (webViewUI.W2 != null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                ((xk1.k0) webViewUI.W2).onLongClick(view);
                ie0.a.i(true, this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$37", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                return true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$37", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
