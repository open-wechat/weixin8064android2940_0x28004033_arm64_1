package com.tencent.mm.plugin.finder.feed.ui;

import wq4.ns0;
import wq4.wd4;

/* loaded from: classes.dex */
public final class tm implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ Boolean f104764d;

    /* renamed from: e */
    public final /* synthetic */ OccupyFinderUI31 f104765e;

    public tm(Boolean bool, OccupyFinderUI31 occupyFinderUI31) {
        this.f104764d = bool;
        this.f104765e = occupyFinderUI31;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        wd4 req = (wd4) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        StringBuilder sb6 = new StringBuilder("switchNotRecClick isChecked:");
        Boolean bool = this.f104764d;
        sb6.append(bool);
        sb6.append(" onModifyResult: ret = ");
        sb6.append(ret.getInteger(1));
        com.tencent.mm.sdk.platformtools.m2.j("OccupyFinderUI31", sb6.toString(), null);
        if (ret.getInteger(1) != 0) {
            ah0.v.V(new sm(this.f104765e, bool));
        }
    }
}
