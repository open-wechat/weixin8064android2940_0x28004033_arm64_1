package com.tencent.mm.plugin.finder.webview;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n1 f128668d;

    public f1(n1 n1Var) {
        this.f128668d = n1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/WebViewLongClickHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n1 n1Var = this.f128668d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = n1Var.f128703f;
        if (i1Var != null && i1Var.i()) {
            n1Var.f128703f.t();
        }
        com.tencent.mm.plugin.scanner.b0.b(n1Var.f().getContext(), n1Var.f().getWebView(), n1Var.f128698a, n1Var.f().getWVTopOffset(), new e1(this));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/WebViewLongClickHelper$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
