package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.ui.tools.i3;

/* loaded from: classes3.dex */
public final class z implements i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175783a;

    public z(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175783a = mPVideoPlayFullScreenView;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        MPVideoPlayFullScreenView.c(this.f175783a);
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
