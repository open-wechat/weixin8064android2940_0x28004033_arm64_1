package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f175750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f175751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double[] f175752g;

    public q(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, double d16, double d17, double[] dArr) {
        this.f175749d = mPVideoPlayFullScreenView;
        this.f175750e = d16;
        this.f175751f = d17;
        this.f175752g = dArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175749d;
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar2 = mPVideoPlayFullScreenView.f175669z;
        if (redesignVideoPlayerSeekBar2 != null) {
            redesignVideoPlayerSeekBar2.setVideoTotalTime((int) this.f175750e);
        }
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar3 = mPVideoPlayFullScreenView.f175669z;
        if (redesignVideoPlayerSeekBar3 != null) {
            redesignVideoPlayerSeekBar3.a((int) this.f175751f);
        }
        double[] dArr = this.f175752g;
        if (dArr != null) {
            if (!(!(dArr.length == 0)) || (redesignVideoPlayerSeekBar = mPVideoPlayFullScreenView.f175669z) == null) {
                return;
            }
            redesignVideoPlayerSeekBar.y((int) dArr[dArr.length - 1]);
        }
    }
}
