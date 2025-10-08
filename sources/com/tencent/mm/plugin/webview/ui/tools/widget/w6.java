package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b7 f177422d;

    public w6(b7 b7Var) {
        this.f177422d = b7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/WebMenuContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f177422d.c();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/WebMenuContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
