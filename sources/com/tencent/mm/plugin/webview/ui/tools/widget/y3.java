package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177439d;

    public y3(n4 n4Var) {
        this.f177439d = n4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/MMWebViewWithController$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n4 n4Var = this.f177439d;
        com.tencent.mm.plugin.webview.core.q0 q0Var = n4Var.G;
        if (q0Var != null) {
            q0Var.V0(q0Var.i(), true, 8);
        }
        View view2 = n4Var.f177288o;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/MMWebViewWithController", "refresh", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/widget/MMWebViewWithController", "refresh", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ProgressBar progressBar = n4Var.f177287n;
        if (progressBar != null) {
            progressBar.setVisibility(n4Var.f177282f.f177028j ? 0 : 8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/MMWebViewWithController$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
