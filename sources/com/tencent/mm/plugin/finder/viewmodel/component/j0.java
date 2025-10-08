package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f126716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f126717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f126718f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(boolean z16, IResponse iResponse, r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f126716d = z16;
        this.f126717e = iResponse;
        this.f126718f = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f126716d, this.f126717e, this.f126718f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.recyclerview.widget.c2 adapter;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f126716d;
        r0 r0Var = this.f126718f;
        if (z16) {
            IResponse iResponse = this.f126717e;
            List incrementList = iResponse.getIncrementList();
            kotlin.jvm.internal.o.e(incrementList, "null cannot be cast to non-null type kotlin.collections.List<out com.tencent.mm.plugin.finder.viewmodel.component.FinderAccountRecommendListItem>");
            if (incrementList.isEmpty()) {
                com.tencent.mm.sdk.platformtools.u2 u2Var = r0.f127568s;
                r0Var.E3(true, false, false);
            } else {
                com.tencent.mm.sdk.platformtools.u2 u2Var2 = r0.f127568s;
                r0Var.getRlLayout().getCommonConfig().f236601c = false;
                RecyclerView recyclerView = r0Var.getRlLayout().getRecyclerView();
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                    Iterator it = incrementList.iterator();
                    boolean z17 = false;
                    int i16 = 0;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        ArrayList arrayList = r0Var.f127576n;
                        if (zHasNext) {
                            Object next = it.next();
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            x xVar = (x) next;
                            if (i16 == 0) {
                                z17 = true;
                            }
                            x xVar2 = (x) ph5.n0.Y(arrayList, i16);
                            if (!(xVar2 != null && xVar2.getItemId() == xVar.getItemId())) {
                                z17 = false;
                            }
                            b32.h.f11556a.k(xVar.f128233d);
                            i16 = i17;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountRecommendListUIC", "finderUsername=" + r0Var.C3() + " isSameFirstPage=" + z17, null);
                            if (!z17) {
                                arrayList.clear();
                                arrayList.addAll(incrementList);
                                adapter.notifyDataSetChanged();
                            }
                        }
                    }
                }
                r0Var.E3(true, true, false);
            }
            r0.f127568s.put(r0Var.C3(), incrementList);
            if (iResponse.getHasMore()) {
                r0Var.getRlLayout().k(true);
            } else {
                r0Var.getRlLayout().l();
            }
        } else {
            com.tencent.mm.sdk.platformtools.u2 u2Var3 = r0.f127568s;
            r0Var.E3(false, true, false);
            r0Var.getRlLayout().k(false);
        }
        return oh5.f0.f319900a;
    }
}
