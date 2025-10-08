package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class xc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ zc f164445d;

    public xc(zc zcVar) {
        this.f164445d = zcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusNotifyItemUIC$showNotifyView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q54.a.f333369a.a(this.f164445d.getContext(), 0, true);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusNotifyItemUIC$showNotifyView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
