package ql;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class w implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ x f337896a;

    public w(x xVar) {
        this.f337896a = xVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        x xVar = this.f337896a;
        m2.j("MicroMsg.Notification.Tool.SoundFixed", "play sound error, player: %s", xVar.f337898g);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = xVar.f337898g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "play sound real error, player: %s,playerIsInit:%s", xVar.f337898g, Boolean.valueOf(xVar.f337897f));
        }
        xVar.f337897f = false;
        return false;
    }
}
