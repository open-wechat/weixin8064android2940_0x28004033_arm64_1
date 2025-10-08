package com.tencent.mm.plugin.fav.ui;

import android.os.SystemClock;

/* loaded from: classes13.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f95537d;

    public k0(FavBaseUI favBaseUI) {
        this.f95537d = favBaseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavBaseUI activity = this.f95537d;
        com.tencent.mm.plugin.fav.ui.adapter.b bVarT6 = activity.T6();
        if (!bVarT6.isEmpty() && SystemClock.elapsedRealtime() - activity.f94731h < 400) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "try refresh, time limit, now %d last %d delay %d", Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(activity.f94731h), 400);
            activity.f94735o.postDelayed(this, 200L);
            return;
        }
        activity.f94728e = false;
        activity.f94731h = SystemClock.elapsedRealtime();
        bVarT6.notifyDataSetChanged();
        if (!activity.f94730g) {
            activity.Y6(bVarT6);
        }
        if (activity.f94729f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "do scroll to first", null);
            activity.f94732i.setSelection(0);
            activity.f94729f = false;
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        r9 r9Var = (r9) d05.z.f207384a.a(activity).a(r9.class);
        r9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[refreshList] call", null);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar.c();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
        if (cVar2 != null) {
            cVar2.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
    }
}
