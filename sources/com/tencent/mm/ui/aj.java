package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class aj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ bj f185553d;

    /* renamed from: e */
    public final /* synthetic */ vi f185554e;

    public aj(bj bjVar, vi viVar) {
        this.f185553d = bjVar;
        this.f185554e = viVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/TipUseDuplicateGroupItemConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f185553d.f186384e;
        if (lVar != null) {
            lVar.invoke(this.f185554e);
        }
        ie0.a.h(this, "com/tencent/mm/ui/TipUseDuplicateGroupItemConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
