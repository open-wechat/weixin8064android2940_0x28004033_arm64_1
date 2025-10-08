package com.tencent.mm.plugin.finder.feed;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class dy implements Runnable {

    /* renamed from: d */
    public final WeakReference f100745d;

    public dy(WeakReference rHelper) {
        kotlin.jvm.internal.o.g(rHelper, "rHelper");
        this.f100745d = rHelper;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderTimelinePresenterHelper", "PoiUpdateTask run!", null);
        qy qyVar = (qy) this.f100745d.get();
        if (qyVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderTimelinePresenterHelper", "PoiUpdateTask run but Helper is null!", null);
            return;
        }
        qyVar.m();
        dy dyVar = qyVar.f103026m;
        if (dyVar != null) {
            qyVar.e().removeCallbacks(dyVar);
        }
        com.tencent.mm.sdk.platformtools.q3 q3VarE = qyVar.e();
        dy dyVar2 = qyVar.f103026m;
        int i16 = qy.f103013p;
        q3VarE.postDelayed(dyVar2, qy.f103012o);
    }
}
