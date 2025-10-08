package com.tencent.mm.ui.chatting;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class e8 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f188502d;

    public e8(ChattingUIFragment chattingUIFragment) {
        this.f188502d = chattingUIFragment;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        rx1.f fVar;
        com.tencent.mm.storage.d3 d3VarS;
        rn0.q qVarU;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingUIFragment$15", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ChattingUIFragment chattingUIFragment = this.f188502d;
        chattingUIFragment.A.l();
        nx4.c cVar = chattingUIFragment.f186525f;
        cVar.f315257e.g0(recyclerView, i16);
        if (i16 == 1) {
            chattingUIFragment.f186640t.d().setTag(R.id.bke, Boolean.TRUE);
        }
        if (i16 == 0) {
            cVar.z();
            if (chattingUIFragment.f186640t.getFirstCompletelyVisiblePosition() == 0) {
                Object tag = chattingUIFragment.f186640t.d().getTag(R.id.bke);
                if (tag == null ? true : ((Boolean) tag).booleanValue()) {
                    if (chattingUIFragment.E.isLoading()) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIFragment", "[rv.onScrollStateChanged] skip auto load!, current is loading", null);
                    } else {
                        View childAt = chattingUIFragment.f186640t.getChildAt(0);
                        if (childAt != null) {
                            int paddingTop = chattingUIFragment.f186640t.getPaddingTop();
                            if (childAt.getTop() == paddingTop) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "[rv.onScrollStateChanged] auto load top more!", null);
                                boolean z16 = (chattingUIFragment.getBounceView() == null || chattingUIFragment.getBounceView().getOffset() == 0) ? false : true;
                                ix4.u uVar = ((ix4.x) ((ix4.j0) cVar.f315255c.a(ix4.j0.class))).f275050f;
                                uVar.getClass();
                                uVar.f275045q = System.currentTimeMillis();
                                chattingUIFragment.A.e(true, z16 ? 0 : 200);
                            } else if (childAt.getTop() < paddingTop) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUIFragment", "[rv.onScrollStateChanged] exception auto load top more wit reset adapter!", null);
                                chattingUIFragment.A.setAdapter(chattingUIFragment.f186639s);
                            }
                        }
                    }
                }
            } else if (chattingUIFragment.f186640t.getLastVisiblePosition() == chattingUIFragment.f186640t.getCount() - 1) {
                com.tencent.mm.pluginsdk.ui.tools.m3 m3Var = chattingUIFragment.f186640t;
                View childAt2 = m3Var.getChildAt(m3Var.getChildCount() - 1);
                if (childAt2 != null && chattingUIFragment.f186640t.getBottom() - chattingUIFragment.A.getBottomHeight() >= childAt2.getBottom()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "[rv.onScrollStateChanged] auto load bottom more!", null);
                    chattingUIFragment.A.c(true);
                }
            }
            ((com.tencent.mm.ui.chatting.adapter.k) chattingUIFragment.f186639s).C0(chattingUIFragment.f186640t.getFirstVisiblePosition() - chattingUIFragment.f186640t.getHeaderViewsCount(), chattingUIFragment.f186640t.getLastVisiblePosition());
            hx4.w wVar = chattingUIFragment.f186639s;
            int firstVisiblePosition = chattingUIFragment.f186640t.getFirstVisiblePosition() - chattingUIFragment.f186640t.getHeaderViewsCount();
            int lastVisiblePosition = chattingUIFragment.f186640t.getLastVisiblePosition();
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
            nx4.c cVar2 = kVar.I;
            if (cVar2 != null && (d3VarS = cVar2.s()) != null && !d3VarS.o2()) {
                LinkedList linkedList = new LinkedList();
                if (firstVisiblePosition <= lastVisiblePosition) {
                    while (true) {
                        com.tencent.mm.storage.i8 i8VarF0 = kVar.F0(firstVisiblePosition);
                        if (i8VarF0 != null && (qVarU = rn0.q.u(i8VarF0.X1())) != null && qVarU.f347435i == 5 && !TextUtils.isEmpty(qVarU.f347439j)) {
                            sj1.b0 b0Var = new sj1.b0();
                            b0Var.f356750a = qVarU.f347439j;
                            b0Var.f356752c = 1;
                            b0Var.f356754e = qVarU.f347415d;
                            b0Var.f356755f = qVarU.f347423f;
                            b0Var.f356756g = qVarU.f347427g;
                            b0Var.f356757h = cVar2.B() ? "groupmessage" : "singlemessage";
                            b0Var.f356753d = 2;
                            linkedList.add(b0Var);
                        }
                        if (firstVisiblePosition == lastVisiblePosition) {
                            break;
                        } else {
                            firstVisiblePosition++;
                        }
                    }
                }
                if (((sj1.u) rg0.j1.s(sj1.u.class)) != null && linkedList.size() > 0) {
                    linkedList.size();
                    ((rj1.c1) ((sj1.f0) rg0.j1.s(sj1.f0.class))).f(linkedList, 2);
                }
            }
        }
        ViewGroup viewGroupD = chattingUIFragment.f186640t.d();
        nz.v vVar = chattingUIFragment.H;
        if (vVar != null && (fVar = ((rx1.d) vVar).f350596a) != null) {
            fVar.a(viewGroupD, i16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment$15", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        rx1.f fVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingUIFragment$15", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        boolean z16 = layoutManager instanceof LinearLayoutManager;
        ChattingUIFragment chattingUIFragment = this.f188502d;
        if (z16 && adapter != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iW = linearLayoutManager.w();
            int iY = (linearLayoutManager.y() - iW) + 1;
            chattingUIFragment.f186525f.f315257e.f0(recyclerView, iW, iY, adapter.getItemCount(), i17);
            ViewGroup viewGroupD = chattingUIFragment.f186640t.d();
            nz.v vVar = chattingUIFragment.H;
            if (vVar != null && (fVar = ((rx1.d) vVar).f350596a) != null) {
                fVar.b(viewGroupD, iW, iY);
            }
        }
        if (ChattingUIFragment.B0(chattingUIFragment) > 0 && (chattingUIFragment.E instanceof hz4.m)) {
            chattingUIFragment.A.l();
            if (chattingUIFragment.f186640t.getFirstVisiblePosition() <= ChattingUIFragment.B0(chattingUIFragment) && chattingUIFragment.f186640t.getFirstCompletelyVisiblePosition() > 0 && i17 < 0) {
                Object tag = chattingUIFragment.f186640t.d().getTag(R.id.bke);
                if ((tag == null ? true : ((Boolean) tag).booleanValue()) && !chattingUIFragment.E.isLoading()) {
                    chattingUIFragment.A.f(true, 0, true);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingUIFragment$15", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
