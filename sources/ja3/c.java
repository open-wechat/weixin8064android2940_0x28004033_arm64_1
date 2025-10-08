package ja3;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ h f278929a;

    public c(h hVar) {
        this.f278929a = hVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        m2.e("MicroMsg.Music.MMMediaPlayer", "onCompletion, stop music", null);
        h hVar = this.f278929a;
        if (hVar.f278938g) {
            hVar.f(false);
        } else {
            hVar.f(true);
        }
    }
}
