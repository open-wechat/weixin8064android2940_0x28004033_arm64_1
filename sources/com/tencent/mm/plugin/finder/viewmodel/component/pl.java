package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLbsSameCityTabFragment;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class pl implements l44.g0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f127425d;

    public pl(FinderHomeUIC finderHomeUIC) {
        this.f127425d = finderHomeUIC;
    }

    @Override // l44.g0
    public final void onDataChanged() {
        Object next;
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            FinderHomeUIC finderHomeUIC = this.f127425d;
            finderHomeUIC.f125534d = true;
            Iterator it = finderHomeUIC.getFragments().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((FinderHomeTabFragment) next) instanceof FinderLbsSameCityTabFragment) {
                        break;
                    }
                }
            }
            FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) next;
            if (finderHomeTabFragment != null) {
                com.tencent.mm.plugin.finder.feed.nr nrVar = ((u70) d05.z.f207384a.b(finderHomeTabFragment).a(u70.class)).f127986d;
                if (nrVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                com.tencent.mm.plugin.finder.feed.qy qyVarJ0 = ((com.tencent.mm.plugin.finder.feed.yx) nrVar).J0();
                if (qyVarJ0.f()) {
                    com.tencent.mm.plugin.finder.feed.zx zxVarC = qyVarJ0.c();
                    com.tencent.mm.sdk.platformtools.m2.j(qyVarJ0.f103019f, "teenModeDataChange forbiddenStatus=" + zxVarC, null);
                    if (zxVarC.h()) {
                        qyVarJ0.l(-4, zxVarC.i());
                    }
                }
            }
        }
    }
}
