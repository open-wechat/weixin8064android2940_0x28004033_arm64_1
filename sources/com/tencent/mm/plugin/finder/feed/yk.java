package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class yk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f105298d;

    public yk(zk zkVar) {
        this.f105298d = zkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoLayout finderVideoLayout;
        zk zkVar = this.f105298d;
        if (zkVar.g().e().getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "check2Play: video is ended", null);
            return;
        }
        Object obj = zkVar.f().f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var == null || (finderVideoLayout = (FinderVideoLayout) zkVar.f().n(R.id.e_k)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "check2Play: play trigger, id=".concat(ah0.v.t(r1Var.getItemId())), null);
        xm2.h9.d(finderVideoLayout, 0, null, null, 7, null);
    }
}
