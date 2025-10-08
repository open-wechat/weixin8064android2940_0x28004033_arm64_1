package com.tencent.mm.plugin.webview.luggage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f172207d;

    public j1(e0 e0Var) {
        this.f172207d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/LuggageMMWebPage$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e0 e0Var = this.f172207d;
        e0Var.f443451i.j(e0Var.u());
        e0Var.f172161x.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/luggage/LuggageMMWebPage$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
