package com.tencent.mm.plugin.finder.search;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class o2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f118360d;

    public o2(p2 p2Var) {
        this.f118360d = p2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderHotSearchInfoDialog$initDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p2 p2Var = this.f118360d;
        p2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HotSearchInfoDialog", "dismissDialog", null);
        o9.i iVar = p2Var.f118371b;
        if (iVar != null) {
            iVar.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderHotSearchInfoDialog$initDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
