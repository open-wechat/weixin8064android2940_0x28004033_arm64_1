package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.p41;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class j1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f115426a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f115427b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f115428c;

    public j1(t1 t1Var, di5.l lVar, long j16) {
        this.f115426a = t1Var;
        this.f115427b = lVar;
        this.f115428c = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("requestFirstDataWithRel enterType=");
        ss0 ss0Var = this.f115426a.h().f115392d;
        sb6.append(ss0Var != null ? Integer.valueOf(ss0Var.getInteger(10)) : null);
        sb6.append(" list=[");
        LinkedList list = ((p41) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        sb6.append(ph5.n0.e0(list, null, null, null, 0, null, g1.f115405d, 31, null));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerPresenter", sb6.toString(), null);
        this.f115426a.f115540q = ((p41) fVar.f66523d).getByteString(2);
        this.f115426a.p(((p41) fVar.f66523d).getInteger(3) == 1);
        LinkedList list2 = ((p41) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list2, "getObject(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            zd2 object_extend = ((FinderObject) obj2).getObject_extend();
            if ((object_extend != null ? (ss0) object_extend.getCustom(0) : null) != null) {
                arrayList.add(obj2);
            }
        }
        t1 t1Var = this.f115426a;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            a2 a2Var = new a2(o30Var.a(finderObject, 64));
            a2Var.f115353e = t1Var.h().f115389a;
            if (a2Var.getItemId() == t1Var.h().f115389a) {
                a2Var.f115352d = true;
            }
            arrayList2.add(a2Var);
        }
        List listT0 = ph5.n0.T0(arrayList2);
        ph5.h0.A(listT0, new h1(this.f115426a));
        if (this.f115427b == null) {
            this.f115426a.f115525b.f115399a.addAll(listT0);
            m0 m0Var = this.f115426a.f115528e;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            m0Var.u();
            if (this.f115426a.f115525b.f115399a.isEmpty()) {
                m0 m0Var2 = this.f115426a.f115528e;
                if (m0Var2 == null) {
                    kotlin.jvm.internal.o.o("viewCallBack");
                    throw null;
                }
                m0Var2.z();
            } else {
                this.f115426a.r(true);
            }
        } else {
            this.f115426a.f115525b.f115399a.clear();
            this.f115426a.f115525b.f115399a.addAll(listT0);
            this.f115426a.r(false);
            if (((ArrayList) listT0).isEmpty()) {
                t1 t1Var2 = this.f115426a;
                m0 m0Var3 = t1Var2.f115528e;
                if (m0Var3 == null) {
                    kotlin.jvm.internal.o.o("viewCallBack");
                    throw null;
                }
                m0Var3.A(new i1(t1Var2, this.f115428c, this.f115427b));
                this.f115427b.invoke(Boolean.FALSE);
            } else {
                this.f115427b.invoke(Boolean.TRUE);
            }
        }
        return oh5.f0.f319900a;
    }
}
