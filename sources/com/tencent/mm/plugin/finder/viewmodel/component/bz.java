package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class bz extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cz f125912g;

    public bz(cz czVar) {
        this.f125912g = czVar;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return ((event instanceof g42.f) && ((g42.f) event).f236016d == 3) || ((event instanceof h42.s) && ((h42.s) event).f258965d == 6);
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        Object next;
        Object next2;
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof g42.f;
        cz czVar = this.f125912g;
        oh5.f0 f0Var = null;
        if (z16) {
            g42.f fVar = (g42.f) ev5;
            if (fVar.f236016d == 3) {
                RecyclerView recyclerViewB3 = cz.B3(czVar);
                androidx.recyclerview.widget.c2 adapter = recyclerViewB3 != null ? recyclerViewB3.getAdapter() : null;
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter != null) {
                    Iterator it = wxRecyclerAdapter.getData().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it.next();
                            if (((c75.c) next2).getItemId() == fVar.f236022j) {
                                break;
                            }
                        }
                    }
                    c75.c cVar = (c75.c) next2;
                    sf2.r1 r1Var = cVar instanceof sf2.r1 ? (sf2.r1) cVar : null;
                    if (r1Var != null) {
                        l52.j0 j0Var = czVar.f126043f;
                        long j16 = fVar.f236020h;
                        j0Var.getClass();
                        if (r1Var.h() == 4 && !j42.i0.z(r1Var.getFeedObject().getFeedObject(), false, 1, null)) {
                            l52.i0 i0Var = j0Var.f295916b;
                            if (i0Var != null) {
                                if (!(i0Var.f295908a.getItemId() == r1Var.getItemId())) {
                                    i0Var = null;
                                }
                                if (i0Var != null) {
                                    i0Var.f295909b = j16;
                                    if (!i0Var.f295910c && j16 > 1) {
                                        ((so3.y) ((qr.d1) bv4.n0.c(qr.d1.class))).ga(j0Var.f295915a, 2, j0Var.b(j0Var.f295916b));
                                        i0Var.f295910c = true;
                                    }
                                    f0Var = oh5.f0.f319900a;
                                }
                            }
                            if (f0Var == null) {
                                j0Var.f295916b = new l52.i0(r1Var, j16, false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (ev5 instanceof h42.s) {
            h42.s sVar = (h42.s) ev5;
            if (sVar.f258965d == 6) {
                RecyclerView recyclerViewB32 = cz.B3(czVar);
                androidx.recyclerview.widget.c2 adapter2 = recyclerViewB32 != null ? recyclerViewB32.getAdapter() : null;
                WxRecyclerAdapter wxRecyclerAdapter2 = adapter2 instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter2 : null;
                if (wxRecyclerAdapter2 != null) {
                    Iterator it5 = wxRecyclerAdapter2.getData().iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it5.next();
                            if (((c75.c) next).getItemId() == sVar.f258972k) {
                                break;
                            }
                        }
                    }
                    BaseFinderFeed baseFinderFeed = next instanceof BaseFinderFeed ? (BaseFinderFeed) next : null;
                    if (baseFinderFeed != null) {
                        czVar.f126041d = baseFinderFeed;
                        l52.j0 j0Var2 = czVar.f126043f;
                        j0Var2.getClass();
                        ff2.f fVar2 = ff2.f.f228669a;
                        b32.s1 contact = baseFinderFeed.getContact();
                        ff2.d dVarC = fVar2.c(contact != null ? contact.O0() : "");
                        boolean zD = fVar2.d(dVarC != null ? Integer.valueOf(dVarC.f228665c) : null);
                        if (baseFinderFeed.h() == 4 && !j42.i0.z(baseFinderFeed.getFeedObject().getFeedObject(), false, 1, null) && zD) {
                            return;
                        }
                        j0Var2.c();
                    }
                }
            }
        }
    }
}
