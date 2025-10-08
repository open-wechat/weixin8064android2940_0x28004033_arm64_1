package com.tencent.mm.plugin.voip.model;

import android.content.Context;
import android.media.AudioTrack;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public class e {
    public yk.a R;

    /* renamed from: u */
    public Context f166377u;

    /* renamed from: w */
    public de5.b f166379w;

    /* renamed from: a */
    public boolean f166357a = false;

    /* renamed from: b */
    public boolean f166358b = true;

    /* renamed from: c */
    public int f166359c = 2;

    /* renamed from: d */
    public int f166360d = 0;

    /* renamed from: e */
    public int f166361e = 0;

    /* renamed from: f */
    public byte[] f166362f = null;

    /* renamed from: g */
    public byte[] f166363g = null;

    /* renamed from: h */
    public byte[] f166364h = null;

    /* renamed from: i */
    public byte[] f166365i = null;

    /* renamed from: j */
    public byte[] f166366j = null;

    /* renamed from: k */
    public int f166367k = 0;

    /* renamed from: l */
    public int f166368l = 0;

    /* renamed from: m */
    public int f166369m = 0;

    /* renamed from: n */
    public int f166370n = 20;

    /* renamed from: o */
    public AudioTrack f166371o = null;

    /* renamed from: p */
    public final AtomicBoolean f166372p = new AtomicBoolean(false);

    /* renamed from: q */
    public b f166373q = null;

    /* renamed from: r */
    public de5.c f166374r = null;

    /* renamed from: s */
    public int f166375s = 0;

    /* renamed from: t */
    public String f166376t = null;

    /* renamed from: v */
    public boolean f166378v = false;

    /* renamed from: x */
    public int f166380x = 0;

    /* renamed from: y */
    public int f166381y = 0;

    /* renamed from: z */
    public int f166382z = 0;
    public int A = 0;
    public int B = 1;
    public int C = 0;
    public long D = 0;
    public int E = 1;
    public int F = 0;
    public int G = -1;
    public int H = 0;
    public final int I = 1;

    /* renamed from: J */
    public int f166356J = 0;
    public final Object K = new Object();
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public int O = 0;
    public int P = 0;
    public int Q = 0;
    public boolean S = false;

    public int a() {
        int i16 = this.f166367k;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "nSamplerate is no init now  ", null);
            return 0;
        }
        AudioTrack audioTrack = this.f166371o;
        if (audioTrack == null) {
            return (this.A * 1000) / i16;
        }
        if (!this.f166357a || audioTrack.getState() == 0) {
            return (this.A * 1000) / this.f166367k;
        }
        try {
            return ((this.f166380x - this.f166371o.getPlaybackHeadPosition()) * 1000) / this.f166367k;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "audioTrack getPlaybackHeadPosition error:%s", e16.getMessage());
            return (this.A * 1000) / this.f166367k;
        }
    }

    public int b(Context context, boolean z16) {
        AtomicBoolean atomicBoolean = this.f166372p;
        this.f166377u = context;
        if (this.f166368l == 2) {
            this.f166359c = 3;
        } else {
            this.f166359c = 2;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(this.f166367k, this.f166359c, 2);
        this.f166360d = minBufferSize;
        if (minBufferSize == -2 || minBufferSize == -1) {
            this.L = 1;
            return -1;
        }
        this.A = minBufferSize;
        this.F = this.E * minBufferSize;
        this.f166360d = this.I * minBufferSize;
        float f16 = (minBufferSize >> 1) / this.f166367k;
        int iA = vn.r.a();
        int i16 = vn.v1.f384935c.f384726m0;
        if ((iA & 1024) != 0) {
            if (i16 <= 0) {
                i16 = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "CPU ARMv7, ablePlayTimer: " + i16, null);
        }
        this.f166358b = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "playBufSize:" + this.f166360d + "  MinBufSizeInMs:" + f16 + ",bPlayTimer:" + this.f166358b, null);
        int iH = h(z16);
        try {
            if (this.f166371o != null) {
                try {
                    atomicBoolean.compareAndSet(false, true);
                    this.f166371o.release();
                } catch (Exception unused) {
                }
            }
            this.f166371o = new sn.e(iH, this.f166367k, this.f166359c, 2, this.f166360d, 1);
            atomicBoolean.compareAndSet(true, false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Voip.AudioPlayer", "new AudioTrack:", e16);
            this.L = 6;
        }
        AudioTrack audioTrack = this.f166371o;
        if (audioTrack == null || audioTrack.getState() == 0) {
            this.L = 2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "AudioPlayer audioTrack.getState() == AudioTrack.STATE_UNINITIALIZED", null);
            if (this.f166371o != null) {
                atomicBoolean.compareAndSet(false, true);
                this.f166371o.release();
            }
            if (iH == 0) {
                this.f166371o = new sn.e(3, this.f166367k, this.f166359c, 2, this.f166360d, 1);
            } else {
                this.f166371o = new sn.e(0, this.f166367k, this.f166359c, 2, this.f166360d, 1);
            }
            atomicBoolean.compareAndSet(true, false);
        }
        AudioTrack audioTrack2 = this.f166371o;
        if (audioTrack2 == null) {
            this.L = 3;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "null == audioTrack return", null);
            return -1;
        }
        if (audioTrack2.getState() == 0) {
            this.L = 3;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "AudioPlayer STATE_UNINITIALIZED call AudioTrack.release() and return", null);
            atomicBoolean.compareAndSet(false, true);
            this.f166371o.release();
            this.f166371o = null;
            return -1;
        }
        int i17 = this.f166360d;
        this.f166362f = new byte[i17];
        int i18 = this.f166370n;
        this.f166365i = new byte[i18];
        if (this.f166358b) {
            this.f166361e = i17;
            this.f166363g = new byte[i17];
            this.f166364h = new byte[i17];
            this.f166366j = new byte[i18];
        }
        this.f166357a = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "dkbt AudioTrack init ok, mode:%d issp:%b m:%d size %d,nSamplerate:%d", Integer.valueOf(nf1.f.fa()), Boolean.valueOf(nf1.f.f310832h.k()), Integer.valueOf(iH), Integer.valueOf(this.f166360d), Integer.valueOf(this.f166367k));
        return (this.f166360d * 1000) / (this.f166367k * 2);
    }

    public int c(int i16, int i17, int i18, int i19) {
        if (true == this.f166357a) {
            return 0;
        }
        this.f166367k = i16;
        this.f166368l = i17;
        this.f166369m = i18;
        this.O = i19;
        this.f166370n = (i16 / 1000) * i17 * i18 * 2;
        this.H = (i16 * 60) / 1000;
        return 1;
    }

    public int d() throws IllegalStateException {
        int i16;
        if (true == this.f166357a) {
            return 1;
        }
        AudioTrack audioTrack = this.f166371o;
        if (audioTrack == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "audioTrack error: audioTrack is null!!", null);
            return 0;
        }
        this.f166357a = true;
        try {
            audioTrack.play();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "audioTrack.play Exception:%s", e16.getMessage());
        }
        AudioTrack audioTrack2 = this.f166371o;
        if (audioTrack2 != null && audioTrack2.getPlayState() != 3) {
            this.L = 4;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "audioTrack play error: AudioTrack.PLAYSTATE_PLAYING, play do not start !", null);
            return 0;
        }
        AudioTrack audioTrack3 = this.f166371o;
        if (audioTrack3 != null && audioTrack3.getState() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "audioTrack error: AudioTrack.STATE_UNINITIALIZED, no more AudioTrack resource!!", null);
            return 0;
        }
        if (this.f166358b) {
            if (this.f166374r != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Voip.AudioPlayer", "Task has been created. " + this.f166374r, null);
                i16 = -1;
            } else {
                i16 = 0;
            }
            if (i16 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "InitAudioRecTimer failed, error code = " + i16, null);
                return 0;
            }
            this.f166374r = ((rd5.t0) rd5.t0.f344539d).e(new d(this), 0L, 20L);
        }
        this.R = new yk.a();
        this.f166379w = new c(this);
        ((rd5.t0) rd5.t0.f344539d).A("AudioPlayer_play");
        ((rd5.t0) rd5.t0.f344539d).h(this.f166379w, "AudioPlayer_play");
        return 1;
    }

    public int e() throws IllegalStateException {
        de5.c cVar = this.f166374r;
        if (cVar != null) {
            cVar.cancel(false);
            this.f166374r = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "audio player call stop play", null);
        if (!this.f166357a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "audio player call stop play failed cause current is not playing ", null);
            return 1;
        }
        this.f166357a = false;
        this.f166356J = 0;
        try {
            i();
        } catch (InterruptedException | CancellationException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.AudioPlayer", e16, "", new Object[0]);
        }
        try {
            if (this.f166371o != null) {
                this.f166372p.compareAndSet(false, true);
                this.f166379w.b();
                ((rd5.t0) rd5.t0.f344539d).A("AudioPlayer_play");
                this.f166371o.stop();
                this.f166371o.release();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "StopPlay stop audioTrack", null);
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "StopPlay audioTrack.stop Exception:%s", e17.getMessage());
        }
        return 1;
    }

    public int f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "audio player call uninit", null);
        if (this.f166371o != null) {
            this.f166372p.compareAndSet(false, true);
            this.f166371o.release();
            this.f166371o = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "audio player call uninit failed cause audio track is null", null);
        }
        this.f166357a = false;
        return 1;
    }

    public int g() {
        AudioTrack audioTrack = this.f166371o;
        return audioTrack != null ? audioTrack.getStreamType() : h(true);
    }

    public final int h(boolean z16) {
        int iG;
        int i16;
        int i17;
        int i18;
        vn.c cVar = vn.v1.f384935c;
        if (cVar.f384703b > 0) {
            iG = nf1.f.f310832h.g(z16);
        } else {
            iG = cVar.D;
            if (iG <= -1) {
                iG = 0;
            }
        }
        if ((z16 && (i16 = cVar.E) > -1) || (!z16 && (i16 = cVar.F) > -1)) {
            iG = i16;
        }
        if (1 != this.O) {
            return iG;
        }
        int i19 = cVar.f384744v0;
        if (i19 > -1) {
            iG = i19;
        }
        return (!z16 || (i18 = cVar.f384746w0) <= -1) ? (z16 || (i17 = cVar.f384748x0) <= -1) ? iG : i17 : i18;
    }

    public final void i() throws ExecutionException, InterruptedException, TimeoutException {
        de5.b bVar = this.f166379w;
        if (bVar != null) {
            try {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                Future future = bVar.f210798d;
                if (future == null || future.isCancelled()) {
                    return;
                }
                bVar.f210798d.get(3L, timeUnit);
            } catch (ExecutionException | TimeoutException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.AudioPlayer", e16, "", new Object[0]);
            }
        }
    }

    public boolean j(boolean z16) throws IllegalStateException {
        int iH = nf1.f.ma() ? 0 : h(z16);
        AudioTrack audioTrack = this.f166371o;
        if (audioTrack != null && iH == audioTrack.getStreamType()) {
            return false;
        }
        e();
        this.f166378v = true;
        if (this.f166368l == 2) {
            this.f166359c = 3;
        } else {
            this.f166359c = 2;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(this.f166367k, this.f166359c, 2);
        this.f166360d = minBufferSize;
        if (minBufferSize == -2 || minBufferSize == -1) {
            this.f166378v = false;
            return false;
        }
        this.f166380x = 0;
        this.f166382z = 0;
        this.B = 1;
        this.C = 0;
        this.D = 0L;
        this.E = 1;
        this.G = -1;
        this.H = 0;
        this.A = minBufferSize;
        this.F = minBufferSize * 1;
        this.f166360d = minBufferSize * this.I;
        if (this.f166371o != null) {
            try {
                this.f166372p.compareAndSet(false, true);
                this.f166379w.b();
                ((rd5.t0) rd5.t0.f344539d).A("AudioPlayer_play");
                this.f166371o.stop();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "AudioPlayer switchSpeakerPhone audioTrack.stop Exception:%s", e16.getMessage());
            }
            this.f166371o.release();
            this.f166371o = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.AudioPlayer", "AudioPlayer dkbt switchSpeakerPhone mode:%d issp:%b m:%d size %d,nSamplerate:%d", Integer.valueOf(nf1.f.fa()), Boolean.valueOf(nf1.f.f310832h.k()), Integer.valueOf(iH), Integer.valueOf(this.f166360d), Integer.valueOf(this.f166367k));
        sn.e eVar = new sn.e(iH, this.f166367k, this.f166359c, 2, this.f166360d, 1);
        this.f166371o = eVar;
        if (eVar.getState() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.AudioPlayer", "AudioPlayer switchSpeakerPhone STATE_UNINITIALIZED call AudioTrack.release() and return", null);
            this.f166372p.compareAndSet(false, true);
            this.f166371o.release();
            this.f166371o = null;
            return false;
        }
        if (this.f166371o == null) {
            this.f166378v = false;
            return false;
        }
        this.f166378v = false;
        d();
        return true;
    }
}
