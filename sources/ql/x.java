package ql;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.io.File;
import java.io.IOException;
import vn.v1;

/* loaded from: classes10.dex */
public class x extends o {

    /* renamed from: f, reason: collision with root package name */
    public boolean f337897f = false;

    /* renamed from: g, reason: collision with root package name */
    public MediaPlayer f337898g = null;

    /* renamed from: h, reason: collision with root package name */
    public Context f337899h = a3.f181960a;

    /* renamed from: i, reason: collision with root package name */
    public q3 f337900i;

    private void b(MediaPlayer mediaPlayer, String str, boolean z16, boolean z17) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Uri uriB;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (x8.K0(str)) {
            uriB = RingtoneManager.getDefaultUri(2);
        } else if (z17) {
            uriB = i1.b(this.f337899h, r6.j(new File(str)));
        } else if (z16) {
            AssetFileDescriptor assetFileDescriptorOpenFd = this.f337899h.getAssets().openFd(str);
            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            assetFileDescriptorOpenFd.close();
            uriB = null;
        } else {
            uriB = Uri.parse(str);
        }
        if (uriB != null) {
            try {
                mediaPlayer.setDataSource(this.f337899h, uriB);
            } catch (IOException unused) {
                if (x8.K0(str)) {
                    m2.j("MicroMsg.Notification.Tool.SoundFixed", "setPlayerDataSource IOException soundUri:%s, isAsset:%s", str, Boolean.valueOf(z16));
                } else {
                    mediaPlayer.setDataSource(this.f337899h, RingtoneManager.getDefaultUri(2));
                }
            }
        }
        m2.j("MicroMsg.Notification.Tool.SoundFixed", "summeranrt setPlayerDataSource tid[%d] [%d]ms", Long.valueOf(Thread.currentThread().getId()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static void c(x xVar, String str, boolean z16, boolean z17) {
        if (xVar.f337899h == null) {
            xVar.f337899h = a3.f181960a;
        }
        Context context = xVar.f337899h;
        if (context == null) {
            m2.s("MicroMsg.Notification.Tool.SoundFixed", "playSound:context is null!!", null);
            return;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager.getStreamVolume(5) == 0) {
                return;
            }
            boolean z18 = true;
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "doPlaySound playerIsInit: %s", Boolean.valueOf(xVar.f337897f));
            if (xVar.f337897f) {
                try {
                    MediaPlayer mediaPlayer = xVar.f337898g;
                    if (mediaPlayer != null) {
                        if (mediaPlayer.isPlaying()) {
                            xVar.f337898g.stop();
                        }
                        xVar.f337898g.release();
                        m2.j("MicroMsg.Notification.Tool.SoundFixed", "try to release player before playSound playerIsInit: %s", Boolean.valueOf(xVar.f337897f));
                    }
                } catch (IllegalStateException unused) {
                    m2.s("MicroMsg.Notification.Tool.SoundFixed", "try to release player before playSound error", null);
                    MediaPlayer mediaPlayer2 = xVar.f337898g;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                }
                xVar.f337897f = false;
            }
            sn.g gVar = new sn.g();
            xVar.f337898g = gVar;
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "doPlaySound player: %s", gVar);
            xVar.b(xVar.f337898g, str, z16, z17);
            if (!audioManager.isWiredHeadsetOn()) {
                audioManager.getStreamVolume(5);
                xVar.f337898g.setOnCompletionListener(new v(xVar));
                xVar.f337898g.setOnErrorListener(new w(xVar));
                xVar.f337898g.setAudioStreamType(5);
                xVar.f337898g.setLooping(true);
                xVar.f337898g.prepare();
                xVar.f337898g.setLooping(false);
                xVar.f337898g.start();
                xVar.f337897f = true;
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.TRUE;
                objArr[1] = Boolean.valueOf(Looper.myLooper() != null);
                if (Looper.getMainLooper() == null) {
                    z18 = false;
                }
                objArr[2] = Boolean.valueOf(z18);
                m2.j("MicroMsg.Notification.Tool.SoundFixed", "doPlaySound start finish playerIsInit:%s, myLooper[%b] mainLooper[%b]", objArr);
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
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "headset on, setSpeakerphoneOn to false", null);
            audioManager.setSpeakerphoneOn(false);
            vn.o oVar = v1.f384945m;
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "notificationSetMode: %s", Integer.valueOf(oVar.G));
            if (oVar.G == 1) {
                m2.j("MicroMsg.Notification.Tool.SoundFixed", "notification set mode enable, set mode now", null);
                if (audioManager.getMode() == 0) {
                    audioManager.setMode(3);
                }
                xVar.f337898g.setOnCompletionListener(new r(xVar, audioManager));
                xVar.f337898g.setOnErrorListener(new s(xVar, audioManager));
            } else {
                xVar.f337898g.setOnCompletionListener(new t(xVar));
                xVar.f337898g.setOnErrorListener(new u(xVar));
            }
            xVar.f337898g.setAudioStreamType(iG);
            xVar.f337898g.setLooping(true);
            xVar.f337898g.prepare();
            float f16 = streamVolume / streamMaxVolume;
            xVar.f337898g.setVolume(f16, f16);
            xVar.f337898g.setLooping(false);
            xVar.f337898g.start();
            xVar.f337897f = true;
        } catch (Exception e16) {
            m2.n("MicroMsg.Notification.Tool.SoundFixed", e16, "PlaySound Exception:", new Object[0]);
            try {
                MediaPlayer mediaPlayer3 = xVar.f337898g;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.release();
                }
                xVar.f337897f = false;
            } catch (Exception e17) {
                m2.n("MicroMsg.Notification.Tool.SoundFixed", e17, "try to release player in Exception:", new Object[0]);
            }
        }
    }

    @Override // ql.o
    public synchronized void a(String str, boolean z16, boolean z17) {
        if (this.f337900i == null) {
            m2.j("MicroMsg.Notification.Tool.SoundFixed", "playSound playHandler == null", null);
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("playSoundThread", 0);
            handlerThreadA.start();
            this.f337900i = new p(this, handlerThreadA.getLooper());
        }
        this.f337900i.removeMessages(305419896);
        this.f337900i.sendEmptyMessageDelayed(305419896, 8000L);
        this.f337900i.post(new q(this, str, z16, z17));
    }
}
