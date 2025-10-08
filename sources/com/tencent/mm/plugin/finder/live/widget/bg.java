package com.tencent.mm.plugin.finder.live.widget;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pj1;
import wq4.ql1;

/* loaded from: classes.dex */
public final class bg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f111341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f111342e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(eg egVar, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f111341d = egVar;
        this.f111342e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        eg egVar = this.f111341d;
        egVar.T = false;
        com.tencent.mm.modelbase.f fVar = this.f111342e;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            egVar.setResp((ql1) fVar.f66523d);
            LinkedList list = ((ql1) fVar.f66523d).getList(4);
            kotlin.jvm.internal.o.f(list, "getMembers(...)");
            od2.o3 o3Var = egVar.Q;
            o3Var.getClass();
            ArrayList arrayList = o3Var.f318432d;
            int size = arrayList.size();
            if (!list.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new od2.m3((pj1) it.next(), 1));
                }
                arrayList.addAll(arrayList2);
                o3Var.notifyItemRangeChanged(size, list.size());
            }
        }
        return oh5.f0.f319900a;
    }
}
