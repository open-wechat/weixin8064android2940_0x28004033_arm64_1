package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class p implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175747d;

    public p(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175747d = mPVideoPlayFullScreenView;
    }

    @Override // oq3.e
    public void a(int i16) {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175747d;
        m2.j(mPVideoPlayFullScreenView.f175648d, "initSeekBar onSeekTo " + i16, null);
        com.tencent.xweb.o0 o0Var = mPVideoPlayFullScreenView.f175668y;
        if (o0Var != null) {
            o0Var.a(i16);
        }
    }

    @Override // oq3.e
    public void b() {
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
