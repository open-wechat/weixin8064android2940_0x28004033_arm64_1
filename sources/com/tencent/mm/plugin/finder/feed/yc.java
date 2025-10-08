package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class yc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f105277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f105278e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(hd hdVar, FinderItem finderItem) {
        super(1);
        this.f105277d = hdVar;
        this.f105278e = finderItem;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreData before lastBuffer ");
        if (this.f105277d.f101048u == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f105277d.f101048u;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        new g32.y3(this.f105278e, this.f105277d.getScene(), this.f105277d.f101048u, this.f105277d.f101037g).j().i(new wc(this.f105277d)).s(new xc(this.f105277d, this.f105278e, task)).m(this.f105277d);
        return oh5.f0.f319900a;
    }
}
