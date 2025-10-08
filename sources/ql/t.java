package ql;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class t implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ x f337893a;

    public t(x xVar) {
        this.f337893a = xVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        x xVar = this.f337893a;
        m2.j("MicroMsg.Notification.Tool.SoundFixed", "WiredHeadset play sound finish, player: %s", xVar.f337898g);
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
