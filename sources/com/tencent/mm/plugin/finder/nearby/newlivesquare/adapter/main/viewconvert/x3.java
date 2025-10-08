package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.o22;

/* loaded from: classes9.dex */
public final class x3 extends rg2.w2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.q f115071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h4 f115072b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tg2.n f115073c;

    public x3(ug2.q qVar, h4 h4Var, tg2.n nVar) {
        this.f115071a = qVar;
        this.f115072b = h4Var;
        this.f115073c = nVar;
    }

    @Override // rg2.w2, rg2.x2
    public void d(int i16, List cards) {
        kotlin.jvm.internal.o.g(cards, "cards");
        ug2.q qVar = this.f115071a;
        if (i16 != qVar.f372870d.f406996d || cards.isEmpty()) {
            return;
        }
        qVar.f372870d.f407000h.addAll(0, cards);
        ArrayList arrayList = new ArrayList(ph5.d0.q(cards, 10));
        Iterator it = cards.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) ((o22) it.next()).getCustom(2);
            arrayList.add(finderObject != null ? new ug2.p((FinderItem) ph5.n0.V(dl2.t.f214868a.j(ph5.b0.c(finderObject), j42.y.d(0), this.f115072b.f114781i)), qVar.f372870d) : null);
        }
        if (!arrayList.isEmpty()) {
            qVar.f372871e.addAll(0, arrayList);
            this.f115073c.notifyItemRangeInserted(0, arrayList.size());
        }
    }
}
