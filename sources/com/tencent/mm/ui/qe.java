package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class qe implements ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f196393d;

    public qe(yd ydVar) {
        this.f196393d = ydVar;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_ORDER_CENTER_TAB_ME_REDDOT_LONG_SYNC;
        yd ydVar = this.f196393d;
        if (obj == y2Var) {
            ydVar.b();
            return;
        }
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != nt0.n8.b().q() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.MainTabUnreadMgr", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
            return;
        }
        ydVar.getClass();
        ol.j.f320412g.a(new ne(ydVar));
        if (iO1 == 143618) {
            ((rd5.t0) rd5.t0.f344539d).g(new ge(ydVar));
        } else if (iO1 == 204817 || iO1 == 204820) {
            ydVar.b();
        }
    }
}
