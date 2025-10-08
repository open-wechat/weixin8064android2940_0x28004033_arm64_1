package com.tencent.mm.plugin.webview.luggage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f172115d;

    public b2(y1 y1Var) {
        this.f172115d = y1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y1 y1Var = this.f172115d;
        if (!y1Var.h()) {
            y1Var.c();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
