package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f124161d;

    public f(h hVar) {
        this.f124161d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f124161d;
        View.OnClickListener onClickListener = hVar.f124284j;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        hVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
