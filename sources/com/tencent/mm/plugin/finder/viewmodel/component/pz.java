package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class pz implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f127454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f127455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f127456f;

    public pz(c00 c00Var, sf2.j0 j0Var, Map map) {
        this.f127454d = c00Var;
        this.f127455e = j0Var;
        this.f127456f = map;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).lh(this.f127454d.getContext(), this.f127455e);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("continue_watch_collection_card", "view_clk", this.f127456f, 25496);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
