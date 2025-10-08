package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class th0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uh0 f108421d;

    public th0(uh0 uh0Var) {
        this.f108421d = uh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ALIAS_GUIDE_SHOW_BOOLEAN_SYNC, Boolean.TRUE);
        uh0 uh0Var = this.f108421d;
        LiveBottomSheetPanel liveBottomSheetPanel = uh0Var.f108553r;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.f();
        }
        com.tencent.mm.sdk.platformtools.m2.j(uh0Var.f108551p, "show", null);
    }
}
