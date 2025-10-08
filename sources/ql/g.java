package ql;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import vn.v1;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f337864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f337865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f337866f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f337867g;

    public g(o oVar, String str, boolean z16, boolean z17) {
        this.f337867g = oVar;
        this.f337864d = str;
        this.f337865e = z16;
        this.f337866f = z17;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, IOException {
        String str = this.f337864d;
        boolean z16 = this.f337865e;
        boolean z17 = this.f337866f;
        o oVar = this.f337867g;
        if (oVar.f337881c == null) {
            oVar.f337881c = a3.f181960a;
        }
        Context context = oVar.f337881c;
        if (context == null) {
            m2.s("MicroMsg.Notification.Tool.Sound", "playSound:context is null!!", null);
            return;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager.getStreamVolume(5) == 0) {
                return;
            }
            q3 q3Var = oVar.f337882d;
            q3Var.removeMessages(305419896);
            q3Var.sendEmptyMessageDelayed(305419896, 8000L);
            boolean z18 = true;
            m2.j("MicroMsg.Notification.Tool.Sound", "doPlaySound playerIsInit: %s", Boolean.valueOf(oVar.f337879a));
            if (oVar.f337879a) {
                try {
                    MediaPlayer mediaPlayer = oVar.f337880b;
                    if (mediaPlayer != null) {
                        if (mediaPlayer.isPlaying()) {
                            oVar.f337880b.stop();
                        }
                        oVar.f337880b.release();
                        m2.j("MicroMsg.Notification.Tool.Sound", "try to release player before playSound playerIsInit: %s", Boolean.valueOf(oVar.f337879a));
                    }
                } catch (IllegalStateException unused) {
                    m2.s("MicroMsg.Notification.Tool.Sound", "try to release player before playSound error", null);
                    MediaPlayer mediaPlayer2 = oVar.f337880b;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                }
                oVar.f337879a = false;
            }
            sn.g gVar = new sn.g();
            oVar.f337880b = gVar;
            m2.j("MicroMsg.Notification.Tool.Sound", "doPlaySound player: %s", gVar);
            oVar.b(oVar.f337880b, str, z16, z17);
            if (!audioManager.isWiredHeadsetOn()) {
                audioManager.getStreamVolume(5);
                oVar.f337880b.setOnCompletionListener(new l(oVar));
                oVar.f337880b.setOnErrorListener(new m(oVar));
                oVar.f337880b.setAudioStreamType(5);
                oVar.f337880b.setLooping(true);
                oVar.f337880b.prepare();
                oVar.f337880b.setLooping(false);
                oVar.f337880b.start();
                oVar.f337879a = true;
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.TRUE;
                objArr[1] = Boolean.valueOf(Looper.myLooper() != null);
                if (Looper.getMainLooper() == null) {
                    z18 = false;
                }
                objArr[2] = Boolean.valueOf(z18);
                m2.j("MicroMsg.Notification.Tool.Sound", "doPlaySound start finish playerIsInit:%s, myLooper[%b] mainLooper[%b]", objArr);
                return;
            }
            int iG = nf1.f.f310832h.g(false);
            float streamVolume = audioManager.getStreamVolume(iG);
            float streamVolume2 = audioManager.getStreamVolume(3);
            float streamMaxVolume = audioManager.getStreamMaxVolume(iG);
            float streamMaxVolume2 = streamVolume2 / audioManager.getStreamMaxVolume(3);
            if (streamVolume / streamMaxVolume > streamMaxVolume2) {
                streamVolume = streamMaxVolume * streamMaxVolume2;
            }
            m2.j("MicroMsg.Notification.Tool.Sound", "headset on, setSpeakerphoneOn to false", null);
            audioManager.setSpeakerphoneOn(false);
            vn.o oVar2 = v1.f384945m;
            m2.j("MicroMsg.Notification.Tool.Sound", "notificationSetMode: %s", Integer.valueOf(oVar2.G));
            if (oVar2.G == 1) {
                m2.j("MicroMsg.Notification.Tool.Sound", "notification set mode enable, set mode now", null);
                if (audioManager.getMode() == 0) {
                    audioManager.setMode(3);
                }
                oVar.f337880b.setOnCompletionListener(new h(oVar, audioManager));
                oVar.f337880b.setOnErrorListener(new i(oVar, audioManager));
            } else {
                oVar.f337880b.setOnCompletionListener(new j(oVar));
                oVar.f337880b.setOnErrorListener(new k(oVar));
            }
            oVar.f337880b.setAudioStreamType(iG);
            oVar.f337880b.setLooping(true);
            oVar.f337880b.prepare();
            float f16 = streamVolume / streamMaxVolume;
            oVar.f337880b.setVolume(f16, f16);
            oVar.f337880b.setLooping(false);
            oVar.f337880b.start();
            oVar.f337879a = true;
        } catch (Exception e16) {
            m2.n("MicroMsg.Notification.Tool.Sound", e16, "PlaySound Exception:", new Object[0]);
            try {
                MediaPlayer mediaPlayer3 = oVar.f337880b;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.release();
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.Notification.Tool.Sound", e17, "try to release player in Exception:", new Object[0]);
            }
        }
    }
}
