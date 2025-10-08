package com.tencent.mm.plugin.finder.drama.detail;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f99465d;

    public g(h hVar) {
        this.f99465d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$initViews$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f99465d;
        i1 i1Var = new i1((Context) hVar.getContext(), 1, false);
        i1Var.f198461i = new e(hVar);
        i1Var.f198469q = new f(hVar);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$initViews$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
