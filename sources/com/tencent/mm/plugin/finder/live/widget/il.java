package com.tencent.mm.plugin.finder.live.widget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class il extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kl f112096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il(kl klVar) {
        super(0);
        this.f112096d = klVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List list = ((zd2.d4) this.f112096d.f112327f.P0(zd2.d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((xd2.p) obj).f422726h) {
                    arrayList.add(obj);
                }
            }
        }
        this.f112096d.f112340v.clear();
        kl klVar = this.f112096d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xd2.p pVar = (xd2.p) it.next();
            String str = pVar.f422721c;
            if (str != null) {
                klVar.f112340v.put(str, pVar);
            }
        }
        kl klVar2 = this.f112096d;
        od2.b5 b5Var = klVar2.f112338t;
        List list2 = ((zd2.d4) klVar2.f112327f.P0(zd2.d4.class)).f443699p;
        kotlin.jvm.internal.o.f(list2, "<get-recomApplylinkMicUserList>(...)");
        synchronized (list2) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((xd2.p) obj2).f422726h) {
                    arrayList2.add(obj2);
                }
            }
        }
        b5Var.w(arrayList2);
        kl klVar3 = this.f112096d;
        od2.b5 b5Var2 = klVar3.f112338t;
        HashMap localApplyMicMap = klVar3.f112340v;
        b5Var2.getClass();
        kotlin.jvm.internal.o.g(localApplyMicMap, "localApplyMicMap");
        b5Var2.f318015e = localApplyMicMap;
        kl klVar4 = this.f112096d;
        od2.b5 b5Var3 = klVar4.f112338t;
        List list3 = ((zd2.d4) klVar4.f112327f.P0(zd2.d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list3, "<get-anchorPkMicUserList>(...)");
        b5Var3.getClass();
        ArrayList arrayList3 = b5Var3.f318017g;
        arrayList3.clear();
        arrayList3.addAll(list3);
        this.f112096d.f112338t.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
