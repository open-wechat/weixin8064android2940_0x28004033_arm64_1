package com.tencent.mm.sdk.platformtools;

import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes6.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f182055d;

    public e6(ITPPlayer iTPPlayer) {
        this.f182055d = iTPPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ITPPlayer iTPPlayer = this.f182055d;
        if (iTPPlayer != null) {
            try {
                iTPPlayer.stopAsync();
            } catch (Exception e16) {
                m2.n("MicroMsg.PlaySoundNew", e16, "onError release player error", new Object[0]);
                return;
            }
        }
        if (iTPPlayer != null) {
            iTPPlayer.release();
        }
    }
}
