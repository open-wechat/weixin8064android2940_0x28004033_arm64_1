package ja3;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d */
    public boolean f278933d = true;

    /* renamed from: e */
    public final /* synthetic */ h f278934e;

    public g(h hVar, c cVar) {
        this.f278934e = hVar;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        h hVar = this.f278934e;
        m2.j("MicroMsg.Music.MMMediaPlayer", "start run play progress task", null);
        while (!this.f278933d) {
            try {
                MediaPlayer mediaPlayer = hVar.f278936e;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    MediaPlayer mediaPlayer2 = hVar.f278936e;
                    int currentPosition = mediaPlayer2.getCurrentPosition();
                    int duration = mediaPlayer2.getDuration();
                    if (currentPosition > 0 && duration > 0) {
                        int i16 = (currentPosition * 100) / duration;
                        if (hVar.f141845a != null) {
                            x3.h(new com.tencent.mm.plugin.music.player.base.g(hVar, i16));
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.MMMediaPlayer", e16, "onPlayUpdate", new Object[0]);
            }
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e17) {
                m2.n("MicroMsg.Music.MMMediaPlayer", e17, "sleep", new Object[0]);
            }
        }
    }
}
