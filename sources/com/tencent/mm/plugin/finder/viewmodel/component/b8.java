package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class b8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f125826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f125827f;

    public b8(c75.s0 s0Var, sf2.j0 j0Var, Map map) {
        this.f125825d = s0Var;
        this.f125826e = j0Var;
        this.f125827f = map;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = this.f125825d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.lh(context, this.f125826e);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("continue_watch_collection_card", "view_clk", this.f125827f, 25496);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
