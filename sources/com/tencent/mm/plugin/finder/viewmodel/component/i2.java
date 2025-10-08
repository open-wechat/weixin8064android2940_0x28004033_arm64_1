package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class i2 extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n2 f126607g;

    public i2(n2 n2Var) {
        this.f126607g = n2Var;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof g42.f) && ((g42.f) event).f236016d == 3;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        Object next;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            if (fVar.f236016d == 3) {
                n2 n2Var = this.f126607g;
                RecyclerView recyclerViewE3 = n2Var.E3();
                androidx.recyclerview.widget.c2 adapter = recyclerViewE3 != null ? recyclerViewE3.getAdapter() : null;
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter != null) {
                    Iterator it = wxRecyclerAdapter.getData().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (((sf2.j5) next).getItemId() == fVar.f236022j) {
                                break;
                            }
                        }
                    }
                    sf2.j5 j5Var = (sf2.j5) next;
                    sf2.r1 r1Var = j5Var instanceof sf2.r1 ? (sf2.r1) j5Var : null;
                    if (r1Var == null || !r1Var.getFeedObject().isLongVideo()) {
                        return;
                    }
                    int iIntValue = ((Number) ((oh5.n) n2Var.f127150f).getValue()).intValue();
                    int i16 = fVar.f236021i;
                    oh5.g gVar = n2Var.f127151g;
                    int iIntValue2 = i16 - ((Number) ((oh5.n) gVar).getValue()).intValue();
                    int i17 = fVar.f236020h;
                    if (iIntValue <= i17 && i17 <= iIntValue2) {
                        r1Var.f355560e = false;
                        ah0.v.V(new g2(n2Var));
                    }
                    if (fVar.f236020h < fVar.f236021i - ((Number) ((oh5.n) gVar).getValue()).intValue() || r1Var.f355560e) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "onEventHappen: delete from history, offset = " + fVar.f236020h + ", total = " + fVar.f236021i + ", feedId = " + fVar.f236022j, null);
                    r1Var.f355560e = true;
                    ah0.v.V(new h2(n2Var, ev5));
                }
            }
        }
    }
}
