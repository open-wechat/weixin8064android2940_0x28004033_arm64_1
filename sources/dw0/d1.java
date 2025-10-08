package dw0;

import android.content.Context;
import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class d1 implements wk.h {

    /* renamed from: a, reason: collision with root package name */
    public MediaPlayer f216568a;

    /* renamed from: b, reason: collision with root package name */
    public String f216569b;

    /* renamed from: c, reason: collision with root package name */
    public wk.e f216570c;

    /* renamed from: d, reason: collision with root package name */
    public wk.f f216571d;

    /* renamed from: e, reason: collision with root package name */
    public final eo.e f216572e;

    /* renamed from: f, reason: collision with root package name */
    public int f216573f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f216574g;

    public d1() {
        this.f216569b = "";
        this.f216570c = null;
        this.f216571d = null;
        this.f216573f = 0;
        this.f216574g = true;
        sn.g gVar = new sn.g();
        this.f216568a = gVar;
        gVar.setOnCompletionListener(new b1(this));
        this.f216568a.setOnErrorListener(new c1(this));
    }

    @Override // wk.h
    public void a(wk.f fVar) {
        this.f216571d = fVar;
    }

    @Override // wk.h
    public void b(wk.e eVar) {
        this.f216570c = eVar;
    }

    @Override // wk.h
    public double c() {
        int i16 = this.f216573f;
        if (i16 != 1 && i16 != 2) {
            return 0.0d;
        }
        try {
            int currentPosition = this.f216568a.getCurrentPosition();
            int duration = this.f216568a.getDuration();
            if (duration != 0) {
                return currentPosition / duration;
            }
            m2.e("MicroMsg.VoicePlayer", "getDuration File[" + this.f216569b + "] Failed", null);
            return 0.0d;
        } catch (Exception e16) {
            m2.e("MicroMsg.VoicePlayer", "getNowProgress File[" + this.f216569b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
            stop();
            return 0.0d;
        }
    }

    @Override // wk.h
    public boolean d(String str, boolean z16, int i16) {
        return k(str, z16, i16);
    }

    @Override // wk.h
    public void e(boolean z16) {
        if (this.f216568a == null || p5.fa()) {
            return;
        }
        int currentPosition = this.f216568a.getCurrentPosition();
        stop();
        sn.g gVar = new sn.g();
        this.f216568a = gVar;
        gVar.setOnCompletionListener(new b1(this));
        this.f216568a.setOnErrorListener(new c1(this));
        k(this.f216569b, z16, currentPosition);
    }

    @Override // wk.h
    public boolean f(boolean z16) {
        eo.e eVar = this.f216572e;
        try {
            if (this.f216573f != 1) {
                m2.e("MicroMsg.VoicePlayer", "pause not STATUS_PLAYING error status:" + this.f216573f, null);
                return false;
            }
            try {
                this.f216568a.pause();
                if (eVar != null && z16 && this.f216574g) {
                    eVar.a();
                }
                this.f216573f = 2;
                return true;
            } catch (Exception e16) {
                m2.e("MicroMsg.VoicePlayer", "pause File[" + this.f216569b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
                this.f216573f = -1;
                if (eVar != null && z16 && this.f216574g) {
                    eVar.a();
                }
                return false;
            }
        } catch (Throwable th6) {
            if (eVar != null && z16 && this.f216574g) {
                eVar.a();
            }
            throw th6;
        }
    }

    @Override // wk.h
    public boolean g(float f16) {
        return false;
    }

    @Override // wk.h
    public int getStatus() {
        return this.f216573f;
    }

    @Override // wk.h
    public void h(boolean z16) {
        this.f216574g = z16;
    }

    @Override // wk.h
    public void i(wk.g gVar) {
        m2.e("MicroMsg.VoicePlayer", "seek not support", null);
    }

    @Override // wk.h
    public boolean isPlaying() {
        return this.f216573f == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(boolean r5, int r6) throws java.lang.IllegalStateException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r4 = this;
            eo.e r0 = r4.f216572e
            java.lang.String r1 = r4.f216569b
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            if (r1 != 0) goto Lb
            return
        Lb:
            r1 = 3
            if (r5 == 0) goto L10
            r5 = r1
            goto L11
        L10:
            r5 = 0
        L11:
            vn.c r2 = vn.v1.f384935c     // Catch: java.lang.Exception -> L48
            boolean r3 = r2.f384701a     // Catch: java.lang.Exception -> L48
            if (r3 == 0) goto L20
            r2.c()     // Catch: java.lang.Exception -> L48
            int r2 = r2.f384715h     // Catch: java.lang.Exception -> L48
            r3 = 1
            if (r2 != r3) goto L20
            goto L21
        L20:
            r1 = r5
        L21:
            if (r0 == 0) goto L2a
            boolean r5 = r4.f216574g     // Catch: java.lang.Exception -> L48
            if (r5 == 0) goto L2a
            r0.b()     // Catch: java.lang.Exception -> L48
        L2a:
            android.media.MediaPlayer r5 = r4.f216568a     // Catch: java.lang.Exception -> L48
            r5.setAudioStreamType(r1)     // Catch: java.lang.Exception -> L48
            android.media.MediaPlayer r5 = r4.f216568a     // Catch: java.lang.Exception -> L48
            java.lang.String r1 = r4.f216569b     // Catch: java.lang.Exception -> L48
            r5.setDataSource(r1)     // Catch: java.lang.Exception -> L48
            android.media.MediaPlayer r5 = r4.f216568a     // Catch: java.lang.Exception -> L48
            r5.prepare()     // Catch: java.lang.Exception -> L48
            if (r6 <= 0) goto L42
            android.media.MediaPlayer r5 = r4.f216568a     // Catch: java.lang.Exception -> L48
            r5.seekTo(r6)     // Catch: java.lang.Exception -> L48
        L42:
            android.media.MediaPlayer r5 = r4.f216568a     // Catch: java.lang.Exception -> L48
            r5.start()     // Catch: java.lang.Exception -> L48
            goto L79
        L48:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "playImp : fail, exception = "
            r6.<init>(r1)
            java.lang.String r1 = r5.getMessage()
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.VoicePlayer"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r1)
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.c4.c(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "exception:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r5)
            if (r0 == 0) goto L79
            boolean r5 = r4.f216574g
            if (r5 == 0) goto L79
            r0.a()
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.d1.j(boolean, int):void");
    }

    public final boolean k(String str, boolean z16, int i16) {
        if (this.f216573f != 0) {
            m2.e("MicroMsg.VoicePlayer", "startPlay error status:" + this.f216573f, null);
            return false;
        }
        m2.j("MicroMsg.VoicePlayer", "startPlay speakerOn:%s,seekTo:%s,", Boolean.valueOf(z16), Integer.valueOf(i16));
        this.f216569b = str;
        try {
            j(z16, i16);
        } catch (Exception e16) {
            try {
                j(true, i16);
            } catch (Exception unused) {
                m2.e("MicroMsg.VoicePlayer", "startPlay File[" + this.f216569b + "] failed", null);
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.VoicePlayer", "exception:%s", c4.c(e16));
                this.f216573f = -1;
                return false;
            }
        }
        this.f216573f = 1;
        return true;
    }

    @Override // wk.h
    public boolean resume() {
        eo.e eVar = this.f216572e;
        try {
            if (this.f216573f != 2) {
                m2.e("MicroMsg.VoicePlayer", "resume not STATUS_PAUSE error status:" + this.f216573f, null);
                return false;
            }
            try {
                this.f216568a.start();
                if (eVar != null && this.f216574g) {
                    eVar.b();
                }
                this.f216573f = 1;
                return true;
            } catch (Exception e16) {
                m2.e("MicroMsg.VoicePlayer", "resume File[" + this.f216569b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
                this.f216573f = -1;
                if (eVar != null && this.f216574g) {
                    eVar.b();
                }
                return false;
            }
        } catch (Throwable th6) {
            if (eVar != null && this.f216574g) {
                eVar.b();
            }
            throw th6;
        }
    }

    @Override // wk.h
    public boolean seek(long j16) {
        m2.e("MicroMsg.VoicePlayer", "seek not support", null);
        return false;
    }

    @Override // wk.h
    public void setMute(boolean z16) {
        if (!js4.d.b() || !js4.d.g()) {
            m2.j("MicroMsg.VoicePlayer", "is not mute mode, don't set mute!!", null);
            return;
        }
        MediaPlayer mediaPlayer = this.f216568a;
        if (mediaPlayer == null) {
            return;
        }
        if (z16) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // wk.h
    public boolean stop() {
        eo.e eVar = this.f216572e;
        int i16 = this.f216573f;
        if (i16 != 1 && i16 != 2) {
            m2.e("MicroMsg.VoicePlayer", "stop not STATUS_PLAYING or STATUS_PAUSE error status:" + this.f216573f, null);
            return false;
        }
        try {
            try {
                this.f216568a.stop();
                this.f216568a.release();
                if (eVar != null && this.f216574g) {
                    eVar.a();
                }
                this.f216573f = 0;
                return true;
            } catch (Exception e16) {
                m2.e("MicroMsg.VoicePlayer", "stop File[" + this.f216569b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
                this.f216573f = -1;
                if (eVar != null && this.f216574g) {
                    eVar.a();
                }
                return false;
            }
        } catch (Throwable th6) {
            if (eVar != null && this.f216574g) {
                eVar.a();
            }
            throw th6;
        }
    }

    public d1(Context context) {
        this();
        this.f216572e = new eo.e(context);
    }
}
