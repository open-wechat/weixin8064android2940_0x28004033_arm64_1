package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class a8 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorUI f103927d;

    public a8(FinderLiveAnchorUI finderLiveAnchorUI) {
        this.f103927d = finderLiveAnchorUI;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        FinderLiveAnchorUI finderLiveAnchorUI = this.f103927d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveAnchorUI.f103529s, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        boolean z17 = i16 > 0;
        if (finderLiveAnchorUI.f103530t == z17) {
            return;
        }
        finderLiveAnchorUI.f103530t = z17;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = finderLiveAnchorUI.f103531u;
        if (t1Var != null) {
            t1Var.keyboardChange(z17, i16);
        }
    }
}
