package ql;

import android.media.AudioManager;
import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class s implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ AudioManager f337891a;

    /* renamed from: b */
    public final /* synthetic */ x f337892b;

    public s(x xVar, AudioManager audioManager) {
        this.f337892b = xVar;
        this.f337891a = audioManager;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        x xVar = this.f337892b;
        m2.j("MicroMsg.Notification.Tool.SoundFixed", "WiredHeadset play sound error, player: %s", xVar.f337898g);
        this.f337891a.setMode(0);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = xVar.f337898g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        xVar.f337897f = false;
        return false;
    }
}
