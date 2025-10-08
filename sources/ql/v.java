package ql;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class v implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ x f337895a;

    public v(x xVar) {
        this.f337895a = xVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        x xVar = this.f337895a;
        m2.j("MicroMsg.Notification.Tool.SoundFixed", "play sound finish, player: %s", xVar.f337898g);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = xVar.f337898g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "play sound real finish, player: %s,playerIsInit:%s", xVar.f337898g, Boolean.valueOf(xVar.f337897f));
        }
        xVar.f337897f = false;
    }
}
