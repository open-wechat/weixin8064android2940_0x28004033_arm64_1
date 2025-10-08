package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class tc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f103213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(hd hdVar) {
        super(0);
        this.f103213d = hdVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        StringBuilder sb6 = new StringBuilder();
        hd hdVar = this.f103213d;
        FinderItem finderItem = hdVar.f101036f;
        sb6.append(ah0.v.t(finderItem != null ? finderItem.getId() : 0L));
        sb6.append(",1,");
        sb6.append(hdVar.f101051x ? 1 : hdVar.f101052y ? 3 : 2);
        g0Var.kvStat(20851, sb6.toString());
        return oh5.f0.f319900a;
    }
}
