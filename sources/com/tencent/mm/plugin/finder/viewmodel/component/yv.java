package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class yv extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileDrawerUIC f128426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(1);
        this.f128426d = finderProfileDrawerUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        bo2.q it = (bo2.q) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderProfileDrawerUIC finderProfileDrawerUIC = this.f128426d;
        Iterator it5 = finderProfileDrawerUIC.f125618q.iterator();
        while (it5.hasNext()) {
            ((w65.d) it5.next()).b();
        }
        finderProfileDrawerUIC.f125618q.clear();
        return oh5.f0.f319900a;
    }
}
