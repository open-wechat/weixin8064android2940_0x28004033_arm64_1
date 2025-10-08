package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cd f174034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a6 f174035e;

    public d6(a6 a6Var, cd cdVar) {
        this.f174035e = a6Var;
        this.f174034d = cdVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a6 a6Var = this.f174035e;
        a6Var.h0("Contact_Scene", e41.t.CTRL_INDEX);
        com.tencent.mm.plugin.webview.model.o5.a(a6Var.c().t7(), 38, 1);
        a6Var.c().H8(this.f174034d.f174001a);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = a6Var.f173835J;
        if (i1Var != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewMenuHelper$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
