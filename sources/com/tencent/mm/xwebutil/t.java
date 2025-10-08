package com.tencent.mm.xwebutil;

import java.util.TimerTask;

/* loaded from: classes6.dex */
public class t extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ XWebAudioPlayerProgress f201511d;

    public t(XWebAudioPlayerProgress xWebAudioPlayerProgress) {
        this.f201511d = xWebAudioPlayerProgress;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        Runnable runnable;
        XWebAudioPlayerProgress xWebAudioPlayerProgress = this.f201511d;
        XWebAudioPlayerProgressBall xWebAudioPlayerProgressBall = xWebAudioPlayerProgress.f201435i;
        if (xWebAudioPlayerProgressBall == null || (runnable = xWebAudioPlayerProgress.f201438o) == null) {
            return;
        }
        xWebAudioPlayerProgressBall.post(runnable);
    }
}
