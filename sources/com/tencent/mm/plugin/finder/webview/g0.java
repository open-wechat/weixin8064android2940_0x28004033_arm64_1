package com.tencent.mm.plugin.finder.webview;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f128670d;

    public g0(l0 l0Var) {
        this.f128670d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/FinderWebViewScrollViewWrapper$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128670d.f128693l.reload();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/FinderWebViewScrollViewWrapper$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
