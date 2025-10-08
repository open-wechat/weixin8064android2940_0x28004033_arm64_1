package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.List;

/* loaded from: classes.dex */
public final class bj extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSubTabView f123883e;

    public bj(FinderSubTabView finderSubTabView) {
        this.f123883e = finderSubTabView;
    }

    @Override // c75.r
    public int e() {
        return R.layout.aet;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        dj item = (dj) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        throw null;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "care_top_tag");
        lq1.v vVarAe = aVar.ae(holder.itemView, 40, 25496);
        View view = holder.itemView;
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        FinderSubTabView finderSubTabView = this.f123883e;
        Context context = finderSubTabView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVarF = fzVar.f(context);
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        Context context2 = finderSubTabView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVarF2 = fzVar.f(context2);
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        Context context3 = finderSubTabView.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVarF3 = fzVar.f(context3);
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        Context context4 = finderSubTabView.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        jz jzVarF4 = fzVar.f(context4);
        lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        kq1.a aVar2 = (kq1.a) vVarAe;
        aVar2.Xd(view, ph5.c1.j(lVarArr));
        aVar2.da(holder.itemView, new aj(holder));
    }
}
