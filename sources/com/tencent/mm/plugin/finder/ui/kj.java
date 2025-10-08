package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c31;
import wq4.p82;
import wq4.w82;

/* loaded from: classes2.dex */
public final class kj implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f121763a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121764b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f121765c;

    public kj(kotlin.jvm.internal.h0 h0Var, FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f121763a = h0Var;
        this.f121764b = finderWxProfileJumpDetailUI;
        this.f121765c = refreshLoadMoreLayout;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList list;
        LinkedList list2;
        LinkedList<p82> list3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            c31 c31Var = (c31) fVar.f66523d;
            this.f121763a.f292782d = c31Var.getByteString(2);
            FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI = this.f121764b;
            int size = finderWxProfileJumpDetailUI.f121148q.size();
            w82 w82Var = (w82) ((c31) fVar.f66523d).getCustom(1);
            ArrayList arrayList = finderWxProfileJumpDetailUI.f121148q;
            int size2 = 0;
            if (w82Var != null && (list3 = w82Var.getList(0)) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (p82 p82Var : list3) {
                    dl2.x xVar = dl2.y.f214881a;
                    kotlin.jvm.internal.o.d(p82Var);
                    AppCompatActivity context = finderWxProfileJumpDetailUI.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    arrayList2.add(xVar.k(1, p82Var, np2.c.e(context)));
                }
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new sf2.j3((gl.dd) it.next()));
                }
                arrayList.addAll(arrayList3);
            }
            StringBuilder sb6 = new StringBuilder("loadmore mentionList: ");
            w82 w82Var2 = (w82) ((c31) fVar.f66523d).getCustom(1);
            sb6.append((w82Var2 == null || (list2 = w82Var2.getList(0)) == null) ? null : Integer.valueOf(list2.size()));
            com.tencent.mm.sdk.platformtools.m2.j("FinderSupportAggregatedMsgConvert", sb6.toString(), null);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f121765c;
            androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayout.getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeInserted(size, arrayList.size() - size);
            }
            if (c31Var.getInteger(6) == 1) {
                w82 w82Var3 = (w82) c31Var.getCustom(1);
                if (w82Var3 != null && (list = w82Var3.getList(0)) != null) {
                    size2 = list.size();
                }
                refreshLoadMoreLayout.N(size2);
            } else {
                RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
