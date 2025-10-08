package ql;

import android.media.MediaPlayer;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class f extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f337863a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, Looper looper) {
        super(looper);
        this.f337863a = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws IllegalStateException {
        o oVar = this.f337863a;
        m2.j("MicroMsg.Notification.Tool.Sound", "play sound handler, try to stop notify mediaplayer playerIsInit:%s", Boolean.valueOf(oVar.f337879a));
        try {
            MediaPlayer mediaPlayer = oVar.f337880b;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    oVar.f337880b.stop();
                }
                oVar.f337880b.release();
                oVar.f337879a = false;
                m2.j("MicroMsg.Notification.Tool.Sound", "play sound handler, try to stop notify mediaplayer done playerIsInit:%s", false);
            }
        } catch (IllegalStateException unused) {
            m2.s("MicroMsg.Notification.Tool.Sound", "Exception in playSoundHander,playerIsInit:%s", Boolean.valueOf(oVar.f337879a));
            MediaPlayer mediaPlayer2 = oVar.f337880b;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
        }
    }
}
