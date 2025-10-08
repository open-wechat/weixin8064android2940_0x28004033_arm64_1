package ql;

import android.media.AudioManager;
import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class h implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioManager f337868a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f337869b;

    public h(o oVar, AudioManager audioManager) {
        this.f337869b = oVar;
        this.f337868a = audioManager;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        o oVar = this.f337869b;
        m2.j("MicroMsg.Notification.Tool.Sound", "WiredHeadset play sound finish, player: %s", oVar.f337880b);
        this.f337868a.setMode(0);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = oVar.f337880b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
    }
}
