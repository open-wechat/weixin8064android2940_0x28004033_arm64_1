package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class qh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rh f124840d;

    /* renamed from: e */
    public final /* synthetic */ tw4.h4 f124841e;

    /* renamed from: f */
    public final /* synthetic */ int f124842f;

    public qh(rh rhVar, tw4.h4 h4Var, int i16) {
        this.f124840d = rhVar;
        this.f124841e = h4Var;
        this.f124842f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderSelfShareBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.t4 t4Var = this.f124840d.f124931e;
        if (t4Var != null) {
            t4Var.onMMMenuItemSelected(this.f124841e, this.f124842f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderSelfShareBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
