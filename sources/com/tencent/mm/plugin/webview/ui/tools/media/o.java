package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class o implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175746d;

    public o(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175746d = mPVideoPlayFullScreenView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        int i16 = MPVideoPlayFullScreenView.f175646y0;
        this.f175746d.p();
        return false;
    }
}
