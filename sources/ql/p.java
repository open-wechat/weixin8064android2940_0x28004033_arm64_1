package ql;

import android.media.MediaPlayer;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class p extends q3 {

    /* renamed from: a */
    public final /* synthetic */ x f337884a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar, Looper looper) {
        super(looper);
        this.f337884a = xVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 305419896) {
            x xVar = this.f337884a;
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "play sound handler, try to stop notify mediaplayer playerIsInit:%s", Boolean.valueOf(xVar.f337897f));
            try {
                try {
                    if (xVar.f337897f) {
                        if (xVar.f337898g.isPlaying()) {
                            xVar.f337898g.stop();
                        }
                        xVar.f337898g.release();
                        m2.j("MicroMsg.Notification.Tool.SoundFixed", "play sound handler, try to stop notify mediaplayer done playerIsInit:%s", Boolean.valueOf(xVar.f337897f));
                    }
                } catch (IllegalStateException e16) {
                    m2.n("MicroMsg.Notification.Tool.SoundFixed", e16, "Exception in playSoundHander,playerIsInit:%s", Boolean.valueOf(xVar.f337897f));
                    MediaPlayer mediaPlayer = xVar.f337898g;
                    if (mediaPlayer != null) {
                        mediaPlayer.release();
                    }
                }
            } finally {
                xVar.f337897f = false;
            }
        }
    }
}
