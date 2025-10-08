package com.tencent.mm.plugin.webview.luggage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f172107d;

    public a2(y1 y1Var) {
        this.f172107d = y1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e0 e0Var = this.f172107d.f172661e;
        if (e0Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            e0Var.f443451i.c(new z1(this));
            ie0.a.h(this, "com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
