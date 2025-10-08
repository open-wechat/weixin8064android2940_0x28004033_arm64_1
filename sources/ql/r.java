package ql;

import android.media.AudioManager;
import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class r implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ AudioManager f337889a;

    /* renamed from: b */
    public final /* synthetic */ x f337890b;

    public r(x xVar, AudioManager audioManager) {
        this.f337890b = xVar;
        this.f337889a = audioManager;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        x xVar = this.f337890b;
        m2.j("MicroMsg.Notification.Tool.SoundFixed", "WiredHeadset play sound finish, player: %s", xVar.f337898g);
        this.f337889a.setMode(0);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = xVar.f337898g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        xVar.f337897f = false;
    }
}
