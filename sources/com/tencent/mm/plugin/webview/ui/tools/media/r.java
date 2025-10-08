package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.xweb.VideoJsCallback;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class r implements VideoJsCallback {

    /* renamed from: a */
    public long f175754a;

    /* renamed from: b */
    public final /* synthetic */ MPVideoPlayFullScreenView f175755b;

    public r(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175755b = mPVideoPlayFullScreenView;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public boolean onSetRequestedOrientation(int i16) {
        return false;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoEmptied() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoEmptied", null);
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoEnded() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoEnded", null);
        MPVideoPlayFullScreenView.d(mPVideoPlayFullScreenView, false);
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
        mPVideoPlayFullScreenView.getMpShareVideoReport().b(mPVideoPlayFullScreenView.f175666x, 7, mPVideoPlayFullScreenView.getEnterId(), 101);
        mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i = 4;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoEnterFullscreen(boolean z16, long j16, double d16, double d17, boolean z17, boolean z18, double d18, double d19, double[] dArr) {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoEnterFullscreen isVideoTag:" + z16 + ", id:" + j16 + ", width:" + d16 + ", height:" + d17 + ", paused:" + z17 + ", seeking:" + z18 + ", currentTime:" + d18 + ", duration:" + d19 + ", buffered:" + Arrays.toString(dArr), null);
        boolean z19 = z17 ^ true;
        mPVideoPlayFullScreenView.E = z19;
        MPVideoPlayFullScreenView.d(mPVideoPlayFullScreenView, z19);
        if (mPVideoPlayFullScreenView.E) {
            mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i = 1;
            mPVideoPlayFullScreenView.getMpShareVideoReport().b(mPVideoPlayFullScreenView.f175666x, mPVideoPlayFullScreenView.getMpShareVideoReport().a(), mPVideoPlayFullScreenView.getEnterId(), 101);
        }
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoError(int i16, String str) {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.e(mPVideoPlayFullScreenView.f175648d, "onVideoError " + i16 + ", " + str, null);
        MPVideoPlayFullScreenView.d(mPVideoPlayFullScreenView, false);
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
        mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i = 4;
        mPVideoPlayFullScreenView.getMpShareVideoReport().f175777e = str;
        mPVideoPlayFullScreenView.getMpShareVideoReport().b(mPVideoPlayFullScreenView.f175666x, 11, mPVideoPlayFullScreenView.getEnterId(), 101);
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoExitFullscreen() {
        m2.j(this.f175755b.f175648d, "onVideoExitFullscreen", null);
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoPause() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoPause", null);
        MPVideoPlayFullScreenView.d(mPVideoPlayFullScreenView, false);
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
        if (mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i != 3) {
            mPVideoPlayFullScreenView.getMpShareVideoReport().b(mPVideoPlayFullScreenView.f175666x, 8, mPVideoPlayFullScreenView.getEnterId(), 101);
        }
        mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i = 3;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoPlay() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoPlay", null);
        MPVideoPlayFullScreenView.d(mPVideoPlayFullScreenView, true);
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
        if (mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i != 2) {
            mPVideoPlayFullScreenView.getMpShareVideoReport().b(mPVideoPlayFullScreenView.f175666x, mPVideoPlayFullScreenView.getMpShareVideoReport().a(), mPVideoPlayFullScreenView.getEnterId(), 101);
        }
        mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i = 2;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoPlaying() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        String str = mPVideoPlayFullScreenView.f175648d;
        if (!mPVideoPlayFullScreenView.E) {
            MPVideoPlayFullScreenView.d(mPVideoPlayFullScreenView, true);
            MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
        }
        mPVideoPlayFullScreenView.getMpShareVideoReport().f175781i = 2;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoRateChange(double d16) {
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoSeeked() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoSeeked", null);
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
        mPVideoPlayFullScreenView.getMpShareVideoReport().b(mPVideoPlayFullScreenView.f175666x, 13, mPVideoPlayFullScreenView.getEnterId(), 101);
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoSeeking() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoSeeking", null);
        x3.h(new d0(mPVideoPlayFullScreenView));
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoSizeUpdate(double d16, double d17) {
        rn0.g1 g1Var = this.f175755b.f175666x;
        if (!(g1Var != null && g1Var.f399820m == 0)) {
            if (!(g1Var != null && g1Var.f399821n == 0)) {
                return;
            }
        }
        if (g1Var != null) {
            g1Var.f399820m = (int) d16;
        }
        if (g1Var == null) {
            return;
        }
        g1Var.f399821n = (int) d17;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoTimeUpdate(double d16, double d17, double[] dArr) {
        if (System.currentTimeMillis() - this.f175754a >= 500) {
            this.f175754a = System.currentTimeMillis();
            x3.h(new q(this.f175755b, d17, d16, dArr));
        }
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        mPVideoPlayFullScreenView.D = d16;
        MPVideoPlayFullScreenView.a(mPVideoPlayFullScreenView);
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoVolumeChange(boolean z16) {
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public void onVideoWaiting() {
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175755b;
        m2.j(mPVideoPlayFullScreenView.f175648d, "onVideoWaiting", null);
        x3.h(new d0(mPVideoPlayFullScreenView));
    }
}
