package iw0;

import android.media.MediaPlayer;
import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;

/* loaded from: classes13.dex */
public class l implements MediaPlayer.OnCompletionListener {
    public l(VoiceSearchLayout voiceSearchLayout, a aVar) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
    }
}
