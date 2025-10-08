package ql;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f337872a;

    public j(o oVar) {
        this.f337872a = oVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        o oVar = this.f337872a;
        m2.j("MicroMsg.Notification.Tool.Sound", "WiredHeadset play sound finish, player: %s", oVar.f337880b);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = oVar.f337880b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
    }
}
