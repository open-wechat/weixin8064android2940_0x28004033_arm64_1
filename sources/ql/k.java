package ql;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f337873a;

    public k(o oVar) {
        this.f337873a = oVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        o oVar = this.f337873a;
        m2.j("MicroMsg.Notification.Tool.Sound", "WiredHeadset play sound error, player: %s", oVar.f337880b);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = oVar.f337880b;
        if (mediaPlayer2 == null) {
            return false;
        }
        mediaPlayer2.release();
        return false;
    }
}
