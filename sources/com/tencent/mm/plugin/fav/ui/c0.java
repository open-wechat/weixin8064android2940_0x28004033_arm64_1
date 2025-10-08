package com.tencent.mm.plugin.fav.ui;

import android.os.SystemClock;

/* loaded from: classes13.dex */
public class c0 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public long f94968d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f94969e;

    public c0(FavBaseUI favBaseUI) {
        this.f94969e = favBaseUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[onNotifyChange] event=%s", str);
        FavBaseUI favBaseUI = this.f94969e;
        favBaseUI.f94736p.removeCallbacks(favBaseUI.f94727J);
        long j16 = this.f94968d;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 <= 200) {
            favBaseUI.f94736p.postDelayed(favBaseUI.f94727J, 200L);
        } else {
            this.f94968d = SystemClock.elapsedRealtime();
            favBaseUI.f94736p.post(favBaseUI.f94727J);
        }
    }
}
