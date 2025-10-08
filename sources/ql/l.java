package ql;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class l implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f337874a;

    public l(o oVar) {
        this.f337874a = oVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        o oVar = this.f337874a;
        m2.j("MicroMsg.Notification.Tool.Sound", "play sound finish, player: %s", oVar.f337880b);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = oVar.f337880b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
            m2.j("MicroMsg.Notification.Tool.Sound", "play sound real finish, player: %s,playerIsInit:%s", oVar.f337880b, Boolean.valueOf(oVar.f337879a));
        }
    }
}
