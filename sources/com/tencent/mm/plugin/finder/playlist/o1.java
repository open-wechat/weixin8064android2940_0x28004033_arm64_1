package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.p41;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class o1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f115478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f115479b;

    public o1(t1 t1Var, boolean z16) {
        this.f115478a = t1Var;
        this.f115479b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f115478a.f115540q = ((p41) fVar.f66523d).getByteString(2);
        if (this.f115479b) {
            this.f115478a.p(((p41) fVar.f66523d).getInteger(3) == 1);
        } else {
            this.f115478a.q(((p41) fVar.f66523d).getInteger(3) == 1);
        }
        LinkedList list = ((p41) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            zd2 object_extend = ((FinderObject) next).getObject_extend();
            if ((object_extend != null ? (ss0) object_extend.getCustom(0) : null) != null) {
                arrayList.add(next);
            }
        }
        t1 t1Var = this.f115478a;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            FinderObject finderObject = (FinderObject) it5.next();
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            a2 a2Var = new a2(o30Var.a(finderObject, 64));
            a2Var.f115353e = t1Var.h().f115389a;
            a2Var.f115352d = false;
            arrayList2.add(a2Var);
        }
        List listT0 = ph5.n0.T0(arrayList2);
        ph5.h0.A(listT0, new n1(this.f115478a));
        if (this.f115479b) {
            int size = this.f115478a.f115525b.f115399a.size();
            this.f115478a.f115525b.f115399a.addAll(listT0);
            WxRecyclerAdapter wxRecyclerAdapter = this.f115478a.f115529f;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyItemRangeInserted(size, ((ArrayList) listT0).size());
        } else {
            this.f115478a.f115525b.f115399a.addAll(0, listT0);
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f115478a.f115529f;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        this.f115478a.g(this.f115479b, ((ArrayList) listT0).size());
        return oh5.f0.f319900a;
    }
}
