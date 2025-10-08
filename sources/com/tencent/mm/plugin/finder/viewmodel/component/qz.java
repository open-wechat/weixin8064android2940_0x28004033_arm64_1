package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class qz implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f127559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f127561f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f127562g;

    public qz(c00 c00Var, c75.s0 s0Var, sf2.j0 j0Var, Map map) {
        this.f127559d = c00Var;
        this.f127560e = s0Var;
        this.f127561f = j0Var;
        this.f127562g = map;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Context context = this.f127560e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c00 c00Var = this.f127559d;
        c00Var.getClass();
        sf2.j0 item = this.f127561f;
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        i1Var.f198461i = xz.f128342d;
        i1Var.f198483x = new yz(c00Var, item);
        i1Var.f198469q = new b00(item, c00Var, context);
        i1Var.u();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("continue_watch_collection_card", "view_long_press", this.f127562g, 25496);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
