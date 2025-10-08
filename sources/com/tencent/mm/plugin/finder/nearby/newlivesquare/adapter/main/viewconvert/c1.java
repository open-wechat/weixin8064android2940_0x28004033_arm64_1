package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.o22;
import wq4.y22;

/* loaded from: classes9.dex */
public final class c1 extends rg2.w2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.o f114677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tg2.f f114678b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f114679c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f114680d;

    public c1(ug2.o oVar, tg2.f fVar, boolean z16, l1 l1Var) {
        this.f114677a = oVar;
        this.f114678b = fVar;
        this.f114679c = z16;
        this.f114680d = l1Var;
    }

    @Override // rg2.w2, rg2.x2
    public void d(int i16, List cards) {
        FinderItem finderItem;
        com.tencent.mm.plugin.finder.feed.model.internal.r0 mVar;
        kotlin.jvm.internal.o.g(cards, "cards");
        ug2.o oVar = this.f114677a;
        if (i16 != oVar.f372867d.f406996d) {
            return;
        }
        ArrayList feeds = oVar.f372868e;
        kotlin.jvm.internal.o.g(feeds, "feeds");
        tg2.f adapter = this.f114678b;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        sf2.j5 j5Var = (sf2.j5) ph5.n0.i0(feeds);
        if (j5Var != null && (j5Var instanceof ug2.a0)) {
            ph5.h0.D(feeds);
            adapter.notifyItemRemoved(feeds.size());
        }
        oVar.f372867d.f407000h.addAll(cards);
        Iterator it = cards.iterator();
        while (it.hasNext()) {
            o22 o22Var = (o22) it.next();
            int integer = o22Var.getInteger(1);
            boolean z16 = this.f114679c;
            if (integer == 10) {
                y22 y22Var = (y22) o22Var.getCustom(4);
                if (y22Var != null) {
                    ArrayList arrayList = oVar.f372868e;
                    ug2.l lVar = new ug2.l(y22Var, oVar.f372867d, o22Var);
                    lVar.f372863h = z16;
                    arrayList.add(lVar);
                }
            } else {
                FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
                if (finderObject != null && (finderItem = (FinderItem) ph5.n0.X(dl2.t.f214868a.j(ph5.b0.c(finderObject), j42.y.d(0), this.f114680d.f114858n))) != null) {
                    ArrayList arrayList2 = oVar.f372868e;
                    if (o22Var.getInteger(1) == 14) {
                        mVar = new ug2.m(finderItem);
                    } else {
                        ug2.n nVar = new ug2.n(finderItem, oVar.f372867d);
                        nVar.f372866f = z16;
                        mVar = nVar;
                    }
                    arrayList2.add(mVar);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingListConvert", "#caller.append nickname=" + finderItem.getNickName() + ", style=" + o22Var.getInteger(1), null);
                }
            }
            adapter.notifyItemInserted(oVar.f372868e.size() - 1);
        }
        ArrayList feeds2 = oVar.f372868e;
        int i17 = oVar.f372867d.f407001i;
        kotlin.jvm.internal.o.g(feeds2, "feeds");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        if (i17 > 0 && !(!ph5.j0.G(feeds2, ug2.a0.class).isEmpty())) {
            feeds2.add(new ug2.a0());
            adapter.notifyItemInserted(feeds2.size() - 1);
        }
    }
}
