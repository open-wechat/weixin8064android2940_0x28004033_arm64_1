package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f139568d;

    public c(i iVar) {
        this.f139568d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/FunctionListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f139568d;
        iVar.f139622m = !iVar.f139622m;
        iVar.f139626q = true;
        iVar.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
