package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class oq implements com.tencent.mm.app.l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq f127311d;

    public oq(pq pqVar) {
        this.f127311d = pqVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        StringBuilder sb6 = new StringBuilder("onAppBackground activity: ");
        sb6.append(str);
        sb6.append(" isCurActDestroy: ");
        pq pqVar = this.f127311d;
        sb6.append(pqVar.f127441d.isDestroyed());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotificationUIC", sb6.toString(), null);
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a) || pqVar.f127441d.isDestroyed()) {
            return;
        }
        qi0.o oVar = qi0.o.f337218a;
        String strR = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f48230ge5);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        String strR2 = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.ge6);
        kotlin.jvm.internal.o.f(strR2, "getString(...)");
        String strR3 = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f48230ge5);
        kotlin.jvm.internal.o.f(strR3, "getString(...)");
        oVar.a(strR, strR2, strR3, pqVar.f127441d.getClass().getName());
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotificationUIC", "onAppForeground activity:" + str, null);
        qi0.o.f337218a.b();
    }
}
