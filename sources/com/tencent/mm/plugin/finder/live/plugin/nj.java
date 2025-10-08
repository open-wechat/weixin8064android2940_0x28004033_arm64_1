package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveGiftTagView;

/* loaded from: classes3.dex */
public final class nj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107573d;

    public nj(rk rkVar) {
        this.f107573d = rkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rk rkVar = this.f107573d;
        FinderLiveGiftTagView finderLiveGiftTagView = rkVar.f108135u;
        int i16 = rk.D1;
        finderLiveGiftTagView.b(i16);
        rkVar.f108135u.getRv().getChildAt(i16).performClick();
    }
}
