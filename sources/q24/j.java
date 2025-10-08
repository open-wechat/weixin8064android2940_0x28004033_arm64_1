package q24;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements MediaPlayer.OnCompletionListener {
    public j(l lVar) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        try {
            mediaPlayer.release();
        } catch (Exception e16) {
            m2.n("MicroMsg.SubCoreVoiceRemind", e16, "", new Object[0]);
        }
    }
}
