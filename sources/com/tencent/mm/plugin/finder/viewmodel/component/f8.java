package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class f8 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f126315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f126316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f126318g;

    public f8(Map map, l8 l8Var, c75.s0 s0Var, sf2.j0 j0Var) {
        this.f126315d = map;
        this.f126316e = l8Var;
        this.f126317f = s0Var;
        this.f126318g = j0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("continue_watch_collection_card", "view_long_press", this.f126315d, 25496);
        l8 l8Var = this.f126316e;
        o55.r rVar = l8Var.f126999h;
        if (rVar != null) {
            rVar.a();
        }
        o55.r rVar2 = l8Var.f126999h;
        if (rVar2 != null) {
            c75.s0 s0Var = this.f126317f;
            View view2 = s0Var.itemView;
            c8 c8Var = new c8(s0Var);
            e8 e8Var = new e8(this.f126318g, l8Var);
            int i16 = TouchableLayout.f200170d;
            rVar2.h(view2, c8Var, e8Var, TouchableLayout.f200170d, TouchableLayout.f200171e);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
