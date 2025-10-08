package rs0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f348881d;

    public c(ITPPlayer iTPPlayer) {
        this.f348881d = iTPPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ITPPlayer iTPPlayer = this.f348881d;
        if (iTPPlayer != null) {
            try {
                iTPPlayer.stopAsync();
            } catch (Exception e16) {
                m2.n("MicroMsg.MusicPlayer", e16, "onError release player error", new Object[0]);
                return;
            }
        }
        if (iTPPlayer != null) {
            iTPPlayer.release();
        }
    }
}
