package com.tencent.mm.plugin.luckymoney.story;

import android.os.SystemClock;
import android.widget.ProgressBar;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes4.dex */
public class q0 implements h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f137213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryVideoManager f137214e;

    public q0(EnvelopeStoryVideoManager envelopeStoryVideoManager, b1 b1Var, int i16) {
        this.f137214e = envelopeStoryVideoManager;
        this.f137213d = b1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137214e;
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "on video end: %s, %s, callback:%s", str, str2, envelopeStoryVideoManager.f137120n);
        a1 a1Var = envelopeStoryVideoManager.f137120n;
        if (a1Var != null) {
            ((e1) a1Var).f137160a.f137127h2.sendEmptyMessage(1);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "onVideoWaiting: %s, %s, %s", str, str2, bool);
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137214e;
        if (envelopeStoryVideoManager.f137113d.isFinishing() || envelopeStoryVideoManager.f137113d.isDestroyed()) {
            envelopeStoryVideoManager.f();
            return;
        }
        int iElapsedRealtime = ((int) SystemClock.elapsedRealtime()) / 1000;
        b1 b1Var = this.f137213d;
        b1Var.f137138g = iElapsedRealtime;
        ProgressBar progressBar = b1Var.f137150s;
        if (progressBar != null) {
            progressBar.bringToFront();
            b1Var.f137150s.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.e("MicroMsg.EnvelopeStoryVideoManager", "onError: %s, %s, %s", str, str2, str3);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        b1 b1Var = this.f137213d;
        g0Var.c(19228, b1Var.f137134c, Integer.valueOf(b1Var.f137144m.getVideoDurationSec()), 2, Integer.valueOf(b1Var.f137140i), Integer.valueOf(b1Var.f137144m.getRealPlayDurationSec()), Integer.valueOf(b1Var.f137139h), 0, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "onVideoWaitingEnd: %s, %s", str, str2);
        b1 b1Var = this.f137213d;
        if (b1Var.f137138g > 0) {
            b1Var.f137139h = (int) (b1Var.f137139h + ((SystemClock.elapsedRealtime() / 1000) - b1Var.f137138g));
            b1Var.f137138g = 0;
        }
        ProgressBar progressBar = b1Var.f137150s;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "onVideoPause: %s, %s", str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "onVideoFirstFrameDraw: %s, %s", str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "onVideoPlay: %s, %s", str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "on prepared: %s, %s", str, str2);
        b1 b1Var = this.f137213d;
        b1Var.f137144m.getVideoDurationSec();
        b1Var.getClass();
        x3.i(new p0(this), 10L);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
