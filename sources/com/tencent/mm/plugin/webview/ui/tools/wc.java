package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class wc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ed f176857d;

    public wc(ed edVar) {
        this.f176857d = edVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewTransHelper webViewTransHelper = this.f176857d.f174072g;
        webViewTransHelper.getClass();
        i90.x0 x0Var = (i90.x0) bv4.n0.c(i90.x0.class);
        Context context = webViewTransHelper.f171711d.getContext();
        kotlin.jvm.internal.o.d(context);
        ((h90.h1) x0Var).Ka(context, null);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
