package ql;

import android.media.AudioManager;
import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioManager f337870a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f337871b;

    public i(o oVar, AudioManager audioManager) {
        this.f337871b = oVar;
        this.f337870a = audioManager;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        o oVar = this.f337871b;
        m2.j("MicroMsg.Notification.Tool.Sound", "WiredHeadset play sound error, player: %s", oVar.f337880b);
        this.f337870a.setMode(0);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = oVar.f337880b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        return false;
    }
}
