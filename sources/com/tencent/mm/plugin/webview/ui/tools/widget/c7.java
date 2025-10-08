package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d7 f176982d;

    public c7(d7 d7Var) {
        this.f176982d = d7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/WebMenuContainerDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d7 d7Var = this.f176982d;
        if (d7Var.isShowing()) {
            d7Var.cancel();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebMenuContainerDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
