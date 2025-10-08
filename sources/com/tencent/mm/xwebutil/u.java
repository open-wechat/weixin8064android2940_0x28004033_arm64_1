package com.tencent.mm.xwebutil;

import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes6.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ XWebAudioPlayerProgress f201512d;

    public u(XWebAudioPlayerProgress xWebAudioPlayerProgress) {
        this.f201512d = xWebAudioPlayerProgress;
    }

    @Override // java.lang.Runnable
    public void run() {
        ITPPlayer iTPPlayer;
        XWebAudioPlayerProgress xWebAudioPlayerProgress = this.f201512d;
        x xVar = xWebAudioPlayerProgress.f201436m;
        if (xVar != null) {
            l lVar = (l) xVar;
            lVar.getClass();
            long durationMs = 0;
            try {
                if (q.b(lVar.f201473a) && (iTPPlayer = q.f201492a.f201502h) != null) {
                    int currentState = iTPPlayer.getCurrentState();
                    durationMs = (currentState == 7 || currentState == 8 || currentState == 9) ? iTPPlayer.getDurationMs() : iTPPlayer.getCurrentPositionMs();
                }
            } catch (Throwable th6) {
                th6.getMessage();
            }
            if (xWebAudioPlayerProgress.f201435i.a(durationMs / xWebAudioPlayerProgress.f201431e, false)) {
                xWebAudioPlayerProgress.f201430d = durationMs;
                xWebAudioPlayerProgress.f201432f.setText(xWebAudioPlayerProgress.a(durationMs));
            }
        }
    }
}
