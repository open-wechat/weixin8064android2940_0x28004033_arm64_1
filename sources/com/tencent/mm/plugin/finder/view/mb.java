package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class mb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eb f124631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f124632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tw4.t4 f124633f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tw4.h4 f124634g;

    public mb(eb ebVar, qb2.fd fdVar, tw4.t4 t4Var, tw4.h4 h4Var) {
        this.f124631d = ebVar;
        this.f124632e = fdVar;
        this.f124633f = t4Var;
        this.f124634g = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderIOSFlowWindowHelper$showTopMemuItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nb.f124668a.c(3, this.f124631d, this.f124632e);
        this.f124633f.onMMMenuItemSelected(this.f124634g, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderIOSFlowWindowHelper$showTopMemuItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
