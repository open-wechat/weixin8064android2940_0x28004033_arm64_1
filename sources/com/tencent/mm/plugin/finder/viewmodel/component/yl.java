package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f128402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cm f128403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f128404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl(boolean z16, cm cmVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f128402d = z16;
        this.f128403e = cmVar;
        this.f128404f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yl(this.f128402d, this.f128403e, this.f128404f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yl ylVar = (yl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ylVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f128402d;
        List list = this.f128404f;
        cm cmVar = this.f128403e;
        if (z16) {
            ArrayList feeds = cmVar.f125993f.f115399a;
            WxRecyclerAdapter wxRecyclerAdapter = cmVar.f126002r;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            boolean z17 = !list.isEmpty();
            kotlin.jvm.internal.o.g(feeds, "feeds");
            sf2.j5 j5Var = (sf2.j5) ph5.n0.i0(feeds);
            if (j5Var != null && (j5Var instanceof ti2.f)) {
                ph5.h0.D(feeds);
                if (z17) {
                    wxRecyclerAdapter.notifyItemRemoved(feeds.size());
                }
            }
            int size = cmVar.f125993f.f115399a.size();
            cmVar.f125993f.f115399a.addAll(list);
            WxRecyclerAdapter wxRecyclerAdapter2 = cmVar.f126002r;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter2.notifyItemRangeInserted(size, list.size());
        } else {
            ArrayList feeds2 = cmVar.f125993f.f115399a;
            WxRecyclerAdapter wxRecyclerAdapter3 = cmVar.f126002r;
            if (wxRecyclerAdapter3 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            boolean z18 = !list.isEmpty();
            kotlin.jvm.internal.o.g(feeds2, "feeds");
            sf2.j5 j5Var2 = (sf2.j5) ph5.n0.X(feeds2);
            if (j5Var2 != null && (j5Var2 instanceof ti2.i)) {
                ph5.h0.B(feeds2);
                if (z18) {
                    wxRecyclerAdapter3.notifyItemRemoved(0);
                }
            }
            cmVar.f125993f.f115399a.addAll(0, list);
            WxRecyclerAdapter wxRecyclerAdapter4 = cmVar.f126002r;
            if (wxRecyclerAdapter4 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter4.notifyItemRangeInserted(0, list.size());
        }
        cm.C3(cmVar, z16);
        return oh5.f0.f319900a;
    }
}
