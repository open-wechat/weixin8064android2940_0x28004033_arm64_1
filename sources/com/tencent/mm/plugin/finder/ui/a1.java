package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes9.dex */
public final class a1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ FinderBaseConversationFragment f121184d;

    public a1(FinderBaseConversationFragment finderBaseConversationFragment) {
        this.f121184d = finderBaseConversationFragment;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        t32.t tVarH;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment$getRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            int i17 = FinderBaseConversationFragment.B;
            FinderBaseConversationFragment finderBaseConversationFragment = this.f121184d;
            RecyclerView.LayoutManager layoutManager = finderBaseConversationFragment.p0().f429156b.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iW = ((LinearLayoutManager) layoutManager).w();
            RecyclerView.LayoutManager layoutManager2 = finderBaseConversationFragment.p0().f429156b.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iY = ((LinearLayoutManager) layoutManager2).y();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderConversationParentUI", "reportChatExpose:" + iW + "--" + iY, null);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (iW >= 0 && iY >= iW) {
                if (iW <= iY) {
                    while (true) {
                        if (finderBaseConversationFragment.b0() instanceof t32.i0) {
                            wm.a aVarB0 = finderBaseConversationFragment.b0();
                            kotlin.jvm.internal.o.e(aVarB0, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversationFirstFixAdapter");
                            t32.i0 i0Var = (t32.i0) aVarB0;
                            tVarH = (iW < 0 || iW >= i0Var.G()) ? (t32.t) i0Var.f360394n.get(iW - i0Var.G()) : i0Var.H(iW);
                        } else {
                            List listV = finderBaseConversationFragment.b0().v();
                            tVarH = listV != null ? (t32.t) listV.get(iW) : null;
                        }
                        String str = tVarH != null ? tVarH.field_sessionId : null;
                        if (str == null) {
                            str = "";
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            linkedHashSet.add(str);
                        }
                        if (iW == iY) {
                            break;
                        } else {
                            iW++;
                        }
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderConversationParentUI", "pageSet" + linkedHashSet + " size:" + linkedHashSet.size(), null);
                fk2.o5 o5Var = fk2.p.f230536c;
                if (o5Var.f230527a) {
                    o5Var.e(linkedHashSet);
                } else {
                    fk2.p.f230535b.e(linkedHashSet);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment$getRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment$getRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment$getRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
