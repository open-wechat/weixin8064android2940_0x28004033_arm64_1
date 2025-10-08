package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.uz0;
import wq4.ws0;

/* loaded from: classes.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l8 f126882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(l8 l8Var) {
        super(1);
        this.f126882d = l8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null || (i16 = fVar.f66520a) != 0 || i16 != 0) {
            FinderRefreshLayout rlLayout = this.f126882d.getRlLayout();
            rlLayout.f(false);
            return rlLayout;
        }
        this.f126882d.f127000i = ((uz0) fVar.f66523d).getByteString(4);
        this.f126882d.f127001m = ((uz0) fVar.f66523d).getInteger(3);
        com.tencent.mm.sdk.platformtools.m2.j(this.f126882d.f127002n, "request CgiFinderGetCollectionWatchingList success, data: " + ((uz0) fVar.f66523d).getList(1).size() + ", lastBuffer: " + this.f126882d.f127000i + ", continueFlage: " + this.f126882d.f127001m, null);
        l8 l8Var = this.f126882d;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        l8Var.getClass();
        LinkedList<ws0> list = ((uz0) resp).getList(1);
        kotlin.jvm.internal.o.f(list, "getCollection_watching_info(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (ws0 ws0Var : list) {
            kotlin.jvm.internal.o.d(ws0Var);
            arrayList.add(new sf2.j0(ws0Var));
        }
        int size = this.f126882d.f126998g.size();
        this.f126882d.f126998g.addAll(arrayList);
        WxRecyclerAdapter wxRecyclerAdapter = this.f126882d.f126997f;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(size, arrayList.size());
        l8 l8Var2 = this.f126882d;
        l8Var2.getRlLayout().f(true);
        if (l8Var2.f127001m == 0) {
            l8Var2.getRlLayout().E(true);
        }
        return oh5.f0.f319900a;
    }
}
