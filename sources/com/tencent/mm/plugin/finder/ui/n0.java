package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;

/* loaded from: classes10.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f121840d;

    public n0(String str) {
        this.f121840d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e80.x0 x0VarDa = ((d80.f2) ((e80.y0) bv4.n0.c(e80.y0.class))).da(this.f121840d, true);
        if (x0VarDa != null && x0VarDa.f219720k == -1) {
            return;
        }
        MultiMediaVideoChecker multiMediaVideoChecker = MultiMediaVideoChecker.f147146a;
        if (ph5.c0.i(0, 12, 35, 54, 55, 69, 70, 71, 72, 72, 95, 96, 101, 102, 107, 108, 129, 130, 133, 134).contains(Integer.valueOf(x0VarDa != null ? x0VarDa.f219720k : 0))) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("select invalid pixelFormat video:");
        sb6.append(x0VarDa != null ? Integer.valueOf(x0VarDa.f219720k) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", sb6.toString(), null);
        mb4.a aVar = mb4.a.f303760a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1371L, 127L, 1L);
    }
}
