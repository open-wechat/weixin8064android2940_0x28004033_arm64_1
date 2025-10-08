package com.tencent.mm.plugin.finder.live.plugin;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class wd extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108862d;

    public wd(vf vfVar) {
        this.f108862d = vfVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$6", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$6", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        String strJ;
        int i18;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$6", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        vf vfVar = this.f108862d;
        RecyclerView.LayoutManager layoutManager = vfVar.B1().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager).y();
        ((zd2.t4) vfVar.P0(zd2.t4.class)).f444092p = iY;
        zd2.t4 t4Var = (zd2.t4) vfVar.P0(zd2.t4.class);
        RecyclerView.LayoutManager layoutManager2 = vfVar.B1().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        t4Var.f444093q = ((LinearLayoutManager) layoutManager2).w();
        if (iY < qb2.nc.G - 1) {
            long j16 = iY + 1;
            long j17 = vfVar.K;
            if (j16 < j17) {
                j16 = j17;
            }
            vfVar.K = j16;
        } else {
            vfVar.K = ((zd2.v0) vfVar.P0(zd2.v0.class)).Q1;
        }
        if (iY == vfVar.F.getItemCount() - 1) {
            vfVar.f108690r.setVisibility(8);
            vfVar.J1(true);
        }
        qb2.w4 w4VarA3 = ((r62.l) vfVar.S0().a(r62.l.class)).A3();
        tb2.e buContext = vfVar.S0();
        int i19 = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444093q;
        w4VarA3.getClass();
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - w4VarA3.f335055b;
        if (w4VarA3.f335059f) {
            w4VarA3.f335059f = System.currentTimeMillis() - w4VarA3.f335055b < ((long) w4VarA3.a());
        }
        boolean z17 = w4VarA3.f335059f && i19 >= (i18 = w4VarA3.f335056c) && i18 > 0;
        int i26 = w4VarA3.f335056c;
        if (!z17) {
            if (w4VarA3.f335058e && !w4VarA3.f335060g && i19 < i26) {
                w4VarA3.f335058e = false;
                di5.p pVar = w4VarA3.f335061h;
                if (pVar != null) {
                    pVar.invoke(Integer.valueOf(i26), Boolean.TRUE);
                }
            }
            w4VarA3.f335060g = false;
        } else if (!w4VarA3.f335058e) {
            zd2.t4 t4Var2 = (zd2.t4) buContext.a(zd2.t4.class);
            int i27 = w4VarA3.f335056c;
            List list = t4Var2.f444085f;
            int type = (i27 < 0 || i27 >= list.size()) ? Integer.MIN_VALUE : ((qb2.fd) list.get(w4VarA3.f335056c)).getType();
            if (type == 20031) {
                long jA = ((long) w4VarA3.a()) - jCurrentTimeMillis >= 5000 ? w4VarA3.a() - jCurrentTimeMillis : 5000L;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCommentStickyHelper", "checkSticky do sticky stickyTime:" + jA + " needStickyTime:" + w4VarA3.a(), null);
                kotlin.jvm.internal.o.d(list);
                qb2.fd fdVar = (qb2.fd) ph5.n0.Y(list, w4VarA3.f335056c);
                if (fdVar != null && (strJ = fdVar.j()) != null) {
                    w4VarA3.f335060g = true;
                    w4VarA3.f335058e = true;
                    di5.p pVar2 = w4VarA3.f335062i;
                    if (pVar2 != null) {
                        pVar2.invoke(strJ, Integer.valueOf(w4VarA3.f335056c));
                    }
                }
                ah0.v.T(jA, new qb2.u4(w4VarA3));
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveCommentStickyHelper", "checkSticky unexpected else. targetStickyCommentMsgIndex:" + w4VarA3.f335056c + " targetMsgType:" + type, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$6", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
