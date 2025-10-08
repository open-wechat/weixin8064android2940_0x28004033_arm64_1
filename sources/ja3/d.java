package ja3;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements MediaPlayer.OnSeekCompleteListener {

    /* renamed from: a */
    public final /* synthetic */ h f278930a;

    public d(h hVar) {
        this.f278930a = hVar;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) throws IllegalStateException {
        h hVar = this.f278930a;
        MediaPlayer mediaPlayer2 = hVar.f278936e;
        if (mediaPlayer2 == null || !mediaPlayer2.isPlaying()) {
            return;
        }
        m2.j("MicroMsg.Music.MMMediaPlayer", "onSeekComplete", null);
        try {
            hVar.f278936e.start();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMMediaPlayer", e16, "start", new Object[0]);
        }
    }
}
