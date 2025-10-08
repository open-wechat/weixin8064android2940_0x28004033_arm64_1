package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class l50 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w50 f107281d;

    public l50(w50 w50Var) {
        this.f107281d = w50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w50 w50Var = this.f107281d;
        if (((zd2.d4) w50Var.P0(zd2.d4.class)).f443700p0) {
            int i16 = w50Var.N + w50Var.P;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "onMicUserNumChange,allMicUserNum:" + i16 + ",curState:" + w50Var.f108804q, null);
            if (i16 == 0) {
                if (w50Var.f108804q == wl0.f108900d) {
                    w50Var.v1(wl0.f108902f, null);
                }
            } else if (i16 > 0 && w50Var.f108804q == wl0.f108902f) {
                w50Var.t1();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "onMicUserNumChange,not in chatting mode", null);
        }
        w50Var.R = null;
    }
}
