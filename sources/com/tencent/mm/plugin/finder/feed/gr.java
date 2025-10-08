package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import wq4.ee2;
import wq4.vl2;

/* loaded from: classes2.dex */
public final class gr extends o9 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(MMActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.finder.feed.o9
    public void a(h42.s ev5) {
        c75.s0 s0Var;
        Object obj;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5.f258975n != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SingleFeedReport", "onCenterFeedChange: ".concat(ah0.v.t(ev5.f258972k)), null);
            RecyclerView recyclerView = this.f102776g;
            androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            MMActivity context = this.f102770a;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            int i16 = jzVar != null ? jzVar.f126830m : 0;
            if (i16 == 6 || i16 == 23 || wxRecyclerAdapter == null || (s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, ev5.f258972k, false, 2, null)) == null || (obj = s0Var.f20435i) == null) {
                return;
            }
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed != null) {
                ee2 hotWordInfo = baseFinderFeed.getFeedObject().getFinderObject().getHotWordInfo();
                if ((hotWordInfo != null ? (vl2) hotWordInfo.getCustom(0) : null) != null) {
                    vl2 vl2Var = (vl2) hotWordInfo.getCustom(0);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(vl2Var != null ? vl2Var.getString(0) : null)) {
                        return;
                    }
                    lf0.g gVar = new lf0.g();
                    gVar.h("feedid", ah0.v.t(ev5.f258972k));
                    vl2 vl2Var2 = (vl2) hotWordInfo.getCustom(0);
                    gVar.h("query_word", vl2Var2 != null ? vl2Var2.getString(0) : null);
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    fk2.f3 f3Var = (fk2.f3) mVarC;
                    String string = gVar.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    String strR = wk5.i0.r(string, ",", ";", false);
                    kotlin.jvm.internal.o.g(context, "context");
                    com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                    fk2.f3.Ma(f3Var, 0, "hotsearch_timelinespot", strR, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.o9
    public void b() {
        this.f102776g = null;
    }
}
