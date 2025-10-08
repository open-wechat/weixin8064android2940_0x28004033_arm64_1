package dw0;

import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.os.Process;
import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.AssetExtension;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import yy0.o1;

/* loaded from: classes13.dex */
public class e0 implements wk.h {
    public static final Object I = new Object();

    /* renamed from: J, reason: collision with root package name */
    public static int f216577J = -1;
    public static int K;
    public final boolean A;
    public volatile boolean B;
    public volatile Runnable C;
    public g0 D;
    public final MediaPlayer.OnCompletionListener E;
    public final MediaPlayer.OnErrorListener F;
    public Future G;
    public volatile int H;

    /* renamed from: a, reason: collision with root package name */
    public AudioTrack f216578a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f216579b;

    /* renamed from: c, reason: collision with root package name */
    public b0 f216580c;

    /* renamed from: d, reason: collision with root package name */
    public final eo.e f216581d;

    /* renamed from: e, reason: collision with root package name */
    public wk.e f216582e;

    /* renamed from: f, reason: collision with root package name */
    public wk.f f216583f;

    /* renamed from: g, reason: collision with root package name */
    public int f216584g;

    /* renamed from: h, reason: collision with root package name */
    public int f216585h;

    /* renamed from: i, reason: collision with root package name */
    public String f216586i;

    /* renamed from: j, reason: collision with root package name */
    public volatile int f216587j;

    /* renamed from: k, reason: collision with root package name */
    public int f216588k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f216589l;

    /* renamed from: m, reason: collision with root package name */
    public final int f216590m;

    /* renamed from: n, reason: collision with root package name */
    public int f216591n;

    /* renamed from: o, reason: collision with root package name */
    public bl.c f216592o;

    /* renamed from: p, reason: collision with root package name */
    public yk.a f216593p;

    /* renamed from: q, reason: collision with root package name */
    public int f216594q;

    /* renamed from: r, reason: collision with root package name */
    public final float f216595r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f216596s;

    /* renamed from: t, reason: collision with root package name */
    public v f216597t;

    /* renamed from: u, reason: collision with root package name */
    public wk.g f216598u;

    /* renamed from: v, reason: collision with root package name */
    public final Object f216599v;

    /* renamed from: w, reason: collision with root package name */
    public volatile long f216600w;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f216601x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f216602y;

    /* renamed from: z, reason: collision with root package name */
    public final List f216603z;

    public e0(float f16) {
        this.f216579b = Boolean.FALSE;
        this.f216582e = null;
        this.f216583f = null;
        this.f216584g = 2;
        this.f216585h = 16000;
        this.f216586i = "";
        this.f216587j = 0;
        this.f216588k = 0;
        this.f216589l = false;
        this.f216591n = 0;
        this.f216592o = null;
        this.f216594q = 8;
        this.f216595r = 1.0f;
        this.f216596s = true;
        this.f216598u = null;
        this.f216599v = new Object();
        this.f216600w = 0L;
        this.f216601x = false;
        this.f216602y = false;
        this.f216603z = new ArrayList();
        this.A = true;
        this.B = false;
        this.C = null;
        this.E = new y(this);
        this.F = new z(this);
        this.G = null;
        this.H = 0;
        int i16 = f216577J + 1;
        f216577J = i16;
        this.f216590m = i16;
        this.f216595r = f16;
        m2.j("MicroMsg.SilkPlayer", "[%d] new Instance", Integer.valueOf(i16));
    }

    public static /* synthetic */ int j(e0 e0Var) {
        int i16 = e0Var.f216588k;
        e0Var.f216588k = i16 + 1;
        return i16;
    }

    public static /* synthetic */ long l(e0 e0Var) {
        long j16 = e0Var.f216600w;
        e0Var.f216600w = 1 + j16;
        return j16;
    }

    public static /* synthetic */ int m(e0 e0Var) {
        int i16 = e0Var.f216591n;
        e0Var.f216591n = i16 + 1;
        return i16;
    }

    public static /* synthetic */ a0 x(e0 e0Var) {
        e0Var.getClass();
        return null;
    }

    public final void A(boolean z16) {
        if (this.f216578a != null) {
            m2.j("MicroMsg.SilkPlayer", "mAudioTrack.stop()", null);
            try {
                I();
            } catch (Exception e16) {
                m2.e("MicroMsg.SilkPlayer", "mAudioTrack.stop() error: %s", e16.getMessage());
            }
            this.f216578a = null;
        }
        this.f216578a = xk.a.a(z16, this.f216585h, this.f216584g, 2, this.f216594q);
        this.f216593p = new yk.a();
        AudioTrack audioTrack = this.f216578a;
        if (audioTrack == null || audioTrack.getState() == 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(161L, 0L, 1L, false);
            g0Var.idkeyStat(161L, 2L, 1L, false);
            try {
                AudioTrack audioTrack2 = this.f216578a;
                if (audioTrack2 != null) {
                    audioTrack2.release();
                    this.f216578a = null;
                }
            } catch (Exception unused) {
            }
        }
        this.H = 0;
    }

    public final boolean B() throws IllegalStateException {
        if (this.f216578a != null) {
            try {
                m2.j("MicroMsg.SilkPlayer", AssetExtension.SCENE_PLAY, null);
                this.f216578a.play();
                this.f216580c = new b0(this, null);
                ((rd5.t0) rd5.t0.f344539d).g(this.f216580c);
                return true;
            } catch (Exception e16) {
                m2.e("MicroMsg.SilkPlayer", "audioTrack error:%s", e16.getMessage());
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(161L, 0L, 1L, false);
                g0Var.idkeyStat(161L, 3L, 1L, false);
            }
        }
        return false;
    }

    public final boolean C(String str) {
        if (str == null) {
            return false;
        }
        try {
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf == -1) {
                m2.s("MicroMsg.SilkPlayer", "ensureFileFloder end == -1", null);
                return false;
            }
            String strSubstring = str.substring(0, iLastIndexOf + 1);
            r6 r6Var = new r6(strSubstring);
            if (!r6Var.m()) {
                m2.j("MicroMsg.SilkPlayer", "ensureFileFloder mkdir:%s,sucess:%s", strSubstring, Boolean.valueOf(r6Var.H() || r6Var.w()));
            }
            return true;
        } catch (Exception e16) {
            m2.s("MicroMsg.SilkPlayer", "ensureFileFloder Exception:", e16.getMessage());
            return false;
        }
    }

    public final void D(String str) throws IOException {
        int iSilkDoDec;
        int i16 = this.f216590m;
        K = i16;
        m2.j("MicroMsg.SilkPlayer", "[%d] SilkDecInit", Integer.valueOf(i16));
        try {
            InputStream inputStreamF = w6.F(str);
            int iAvailable = inputStreamF.available();
            long j16 = (iAvailable * 1000) / 23900;
            int minBufferSize = AudioTrack.getMinBufferSize(this.f216585h, 2, 2) * 2;
            if (!nf1.f.ma() || iAvailable >= minBufferSize) {
                this.f216594q = 8;
            } else {
                this.f216594q = 1;
            }
            byte[] bArr = new byte[iAvailable];
            inputStreamF.read(bArr, 0, iAvailable);
            this.f216585h = MediaRecorder.SilkGetEncSampleRate(new byte[]{bArr[0]}, 0L);
            v vVar = this.f216597t;
            if (vVar != null) {
                m2.j("MicroMsg.SilkPlayer", "silkdec uninit success: %d" + MediaRecorder.SilkDecUnInit(vVar.f216731a), null);
            }
            this.f216597t = new v(this.f216585h, bArr, iAvailable);
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_msg_voice_silk_agc, -1);
            if (1 == iSa || iSa == 0) {
                MediaRecorder.SetVoiceSilkDecControl(100, new byte[]{(byte) iSa}, 1, this.f216597t.f216731a);
            }
            boolean zCa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ca();
            int iFa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).fa();
            int iGa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ga();
            m2.j("MicroMsg.SilkPlayer", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
            if (zCa) {
                byte[] bArr2 = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
                MediaRecorder.SetVoiceSilkDecControl(300, bArr2, 8, this.f216597t.f216731a);
                m2.j("MicroMsg.SilkPlayer", "WaveHAid, params:%d,%d,%d,%d, len:%d", Byte.valueOf(bArr2[0]), Byte.valueOf(bArr2[1]), Byte.valueOf(bArr2[2]), Byte.valueOf(bArr2[3]), 8);
            }
            inputStreamF.close();
            byte[] bArr3 = new byte[AudioTrack.getMinBufferSize(this.f216585h, 2, 2) * 2];
            short s16 = (short) ((this.f216585h * 20) / 1000);
            for (int i17 = 0; i17 < this.f216591n; i17++) {
                v vVar2 = this.f216597t;
                if (vVar2 != null && (iSilkDoDec = MediaRecorder.SilkDoDec(bArr3, s16, vVar2.f216731a)) <= 0) {
                    m2.e("MicroMsg.SilkPlayer", "[%d], skip frame failed: %d", Integer.valueOf(this.f216590m), Integer.valueOf(iSilkDoDec));
                    return;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(161L, 0L, 1L, false);
            g0Var.idkeyStat(161L, 1L, 1L, false);
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
            MediaPlayer.OnErrorListener onErrorListener = this.F;
            if (onErrorListener != null) {
                ((z) onErrorListener).onError(null, 0, 0);
            }
            this.f216587j = 0;
        }
    }

    public final boolean E(boolean z16, int i16) {
        eo.e eVar = this.f216581d;
        if (!w6.k(this.f216586i)) {
            return false;
        }
        try {
            A(z16);
            AudioTrack audioTrack = this.f216578a;
            if (audioTrack != null) {
                audioTrack.setVolume(this.f216579b.booleanValue() ? 0.0f : 1.0f);
                if (eVar != null && this.f216596s) {
                    eVar.b();
                }
                return B();
            }
        } catch (Exception e16) {
            if (eVar != null && this.f216596s) {
                eVar.a();
            }
            m2.e("MicroMsg.SilkPlayer", "playImp : fail, exception = " + e16.getMessage(), null);
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
        }
        return false;
    }

    public String F(String str, String str2) {
        InputStream inputStreamF;
        if (this.f216587j != 0) {
            m2.e("MicroMsg.SilkPlayer", "startPlay error status:" + this.f216587j, null);
            return null;
        }
        this.f216587j = 1;
        this.f216586i = str;
        try {
            inputStreamF = w6.F(str);
            try {
                int iAvailable = inputStreamF.available();
                byte[] bArr = new byte[iAvailable];
                inputStreamF.read(bArr, 0, iAvailable);
                int iSilkGetEncSampleRate = MediaRecorder.SilkGetEncSampleRate(new byte[]{bArr[0]}, 0L);
                this.f216585h = iSilkGetEncSampleRate;
                v vVar = new v(iSilkGetEncSampleRate, bArr, iAvailable);
                m2.j("MicroMsg.SilkPlayer", "[%d] SilkDecInit in silkToPcm", Integer.valueOf(this.f216590m));
                inputStreamF.close();
                return G(str2, vVar);
            } catch (Exception e16) {
                e = e16;
                m2.e("MicroMsg.SilkPlayer", "silkToPcm, file[%s], exception: %s", this.f216586i, e.getMessage());
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e));
                this.f216587j = -1;
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException e17) {
                        m2.n("MicroMsg.SilkPlayer", e17, "", new Object[0]);
                    }
                }
                return null;
            }
        } catch (Exception e18) {
            e = e18;
            inputStreamF = null;
        }
    }

    public final String G(String str, v vVar) throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
        OutputStream outputStreamL;
        if (!w6.k(this.f216586i)) {
            m2.e("MicroMsg.SilkPlayer", "hakon silkToPcmImpl(), file not exist, fileName = %s", this.f216586i);
            return null;
        }
        if (vVar == null) {
            m2.e("MicroMsg.SilkPlayer", "silkDecode is null.", null);
            return null;
        }
        try {
            try {
                Process.setThreadPriority(-16);
                byte[] bArr = new byte[AudioTrack.getMinBufferSize(this.f216585h, 2, 2) << 1];
                short s16 = (short) ((this.f216585h * 20) / 1000);
                C(str);
                outputStreamL = w6.L(str, false);
                while (true) {
                    try {
                        if (this.f216587j != 1 && this.f216587j != 2) {
                            break;
                        }
                        int iSilkDoDec = MediaRecorder.SilkDoDec(bArr, s16, vVar.f216731a);
                        if (iSilkDoDec < 0) {
                            this.f216587j = 0;
                        } else {
                            while (this.f216589l) {
                                Thread.sleep(20L);
                            }
                            outputStreamL.write(bArr, 0, s16 * 2);
                            outputStreamL.flush();
                            if (iSilkDoDec == 0) {
                                this.f216587j = 0;
                            }
                        }
                    } catch (Exception e16) {
                        e = e16;
                        m2.e("MicroMsg.SilkPlayer", "hakon silkToPcmImpl thread exception: " + e.getMessage(), null);
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e));
                        this.f216587j = 0;
                        if (outputStreamL != null) {
                            try {
                                outputStreamL.close();
                            } catch (IOException e17) {
                                m2.n("MicroMsg.SilkPlayer", e17, "", new Object[0]);
                            }
                        }
                        return null;
                    }
                }
                outputStreamL.close();
                int iSilkDecUnInit = MediaRecorder.SilkDecUnInit(vVar.f216731a);
                m2.j("MicroMsg.SilkPlayer", "[%d] SilkDecUnInit in silkToPcmImpl", Integer.valueOf(this.f216590m));
                if (iSilkDecUnInit != 0) {
                    m2.e("MicroMsg.SilkPlayer", "hakon silkToPcmImpl res: " + iSilkDecUnInit, null);
                }
                return str;
            } catch (Exception e18) {
                e = e18;
                outputStreamL = null;
            }
        } catch (Exception e19) {
            m2.e("MicroMsg.SilkPlayer", "hakon silkToPcmImpl exception: " + e19.getMessage(), null);
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e19));
            return null;
        }
    }

    public final boolean H(String str, boolean z16, int i16, boolean z17) {
        Future future;
        if (this.f216587j != 0) {
            m2.e("MicroMsg.SilkPlayer", "startPlay error status:" + this.f216587j, null);
            return false;
        }
        if (this.f216587j == 4 && (future = this.G) != null && !future.isDone() && !this.G.cancel(false)) {
            m2.e("MicroMsg.SilkPlayer", "cancel error", null);
            return false;
        }
        if (o1.H) {
            F(str, wk.i0.f392580b);
        }
        if (z17) {
            ((ArrayList) this.f216603z).clear();
        }
        m2.j("MicroMsg.SilkPlayer", "startPlay", null);
        this.f216587j = 1;
        this.f216586i = str;
        synchronized (I) {
            D(str);
        }
        if (o1.H) {
            this.f216592o = new bl.c(wk.i0.f392579a, this.f216584g == 2 ? 1 : 2, this.f216585h, 2);
        }
        try {
            return E(z16, i16);
        } catch (Exception e16) {
            try {
                return E(true, i16);
            } catch (Exception unused) {
                m2.e("MicroMsg.SilkPlayer", "startPlay File[" + this.f216586i + "] failed", null);
                boolean z18 = x8.f182599a;
                m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
                this.f216587j = -1;
                return false;
            }
        }
    }

    public void I() {
        if (this.f216578a != null) {
            m2.j("MicroMsg.SilkPlayer", "mAudioTrack.stop()", null);
            this.f216578a.stop();
            this.f216578a.release();
            this.f216578a = null;
            if (this.B) {
                m2.j("MicroMsg.SilkPlayer", "stopAudioTrack: needCheckComplete", null);
                this.B = false;
                Runnable runnable = this.C;
                this.C = null;
                if (runnable != null) {
                    Future future = this.G;
                    if (future != null && !future.isDone()) {
                        m2.e("MicroMsg.SilkPlayer", "stopAudioTrack has uncompleted task", null);
                    }
                    rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
                    t0Var.getClass();
                    this.G = t0Var.j(runnable, 0L);
                }
            }
        }
        yk.a aVar = this.f216593p;
        if (aVar != null) {
            String str = this.f216586i;
            AudioTrack audioTrack = this.f216578a;
            aVar.b(1, 0, str, audioTrack != null ? audioTrack.getStreamType() : 0);
            this.f216593p.c(0);
            this.f216593p.e(0);
            this.f216593p.d(0);
        }
    }

    @Override // wk.h
    public void a(wk.f fVar) {
        this.f216583f = fVar;
    }

    @Override // wk.h
    public void b(wk.e eVar) {
        this.f216582e = eVar;
    }

    @Override // wk.h
    public double c() {
        return 0.0d;
    }

    @Override // wk.h
    public boolean d(String str, boolean z16, int i16) {
        String str2 = this.f216586i;
        return (str2 == null || !str2.equals(str)) ? H(str, z16, i16, true) : H(str, z16, i16, false);
    }

    @Override // wk.h
    public void e(boolean z16) throws IllegalStateException {
        this.f216589l = true;
        this.f216584g = 2;
        A(z16);
        try {
            this.f216578a.play();
        } catch (Exception e16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(161L, 0L, 1L, false);
            g0Var.idkeyStat(161L, 3L, 1L, false);
            m2.e("MicroMsg.SilkPlayer", "audioTrack error:%s", e16.getMessage());
        }
        this.f216589l = false;
    }

    @Override // wk.h
    public boolean f(boolean z16) {
        if (this.f216587j != 1) {
            return false;
        }
        this.f216587j = 2;
        synchronized ("") {
            try {
                m2.j("MicroMsg.SilkPlayer", "before mOk.wait", null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                "".wait(1000L);
                m2.j("MicroMsg.SilkPlayer", "after mOk.wait time:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
                return false;
            }
        }
        eo.e eVar = this.f216581d;
        if (eVar != null && z16) {
            eVar.a();
        }
        return true;
    }

    @Override // wk.h
    public boolean g(float f16) {
        m2.j("MicroMsg.SilkPlayer", "setPlaySpeed() called with: speed = [" + f16 + "]", null);
        float f17 = this.f216595r;
        if (f16 > f17) {
            m2.s("MicroMsg.SilkPlayer", "speed is too high, limited to %f", Float.valueOf(f17));
            f16 = f17;
        }
        if (this.D == null) {
            this.D = new g0(this.f216585h, 1);
        }
        this.D.f216615d = f16;
        return true;
    }

    @Override // wk.h
    public int getStatus() {
        return this.f216587j;
    }

    @Override // wk.h
    public void h(boolean z16) {
        this.f216596s = z16;
    }

    @Override // wk.h
    public void i(wk.g gVar) {
        this.f216598u = gVar;
    }

    @Override // wk.h
    public boolean isPlaying() {
        b0 b0Var;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f216587j == 1);
        b0 b0Var2 = this.f216580c;
        objArr[1] = b0Var2;
        objArr[2] = Boolean.valueOf(b0Var2 == null || b0Var2.d());
        m2.j("MicroMsg.SilkPlayer", "isPlaying %s and mPlayRunnable is %s && mPlayRunnable is done %s", objArr);
        return this.f216587j == 1 || this.f216587j == 4 || !(this.f216587j == 1 || (b0Var = this.f216580c) == null || b0Var.d());
    }

    @Override // wk.h
    public boolean resume() {
        if (this.f216587j != 2) {
            return false;
        }
        this.f216587j = 1;
        synchronized ("") {
            try {
                m2.j("MicroMsg.SilkPlayer", "before mpause.notify", null);
                "".notifyAll();
                m2.j("MicroMsg.SilkPlayer", "after mpause.notify", null);
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
                return false;
            }
        }
        eo.e eVar = this.f216581d;
        if (eVar != null && this.f216596s) {
            eVar.b();
        }
        return true;
    }

    @Override // wk.h
    public boolean seek(long j16) {
        m2.j("MicroMsg.SilkPlayer", "seek: " + j16, null);
        if (this.f216587j == 0) {
            wk.g gVar = this.f216598u;
            if (gVar != null) {
                ((vk.b) gVar).a(this.f216600w * 20);
            }
            m2.j("MicroMsg.SilkPlayer", "now stop, can not seek", null);
            return false;
        }
        if (this.f216587j == 4) {
            Future future = this.G;
            if (future == null || future.isDone() || !this.G.cancel(false)) {
                m2.e("MicroMsg.SilkPlayer", "cancel previous stopping error", null);
                return false;
            }
            m2.j("MicroMsg.SilkPlayer", "cancel previous stopping", null);
            if (this.f216580c == null) {
                m2.e("MicroMsg.SilkPlayer", "playing runnable is null", null);
                return false;
            }
            this.f216587j = 1;
            ((rd5.t0) rd5.t0.f344539d).g(this.f216580c);
        }
        if (this.f216587j != 1) {
            m2.j("MicroMsg.SilkPlayer", "not playing, can not seek", null);
            return false;
        }
        synchronized (this.f216599v) {
            this.f216600w = j16 / 20;
            this.f216601x = true;
        }
        return true;
    }

    @Override // wk.h
    public void setMute(boolean z16) {
        if (!js4.d.b() || !js4.d.g()) {
            m2.j("MicroMsg.SilkPlayer", "is not mute mode, don't set mute!!", null);
            this.f216579b = Boolean.FALSE;
            return;
        }
        m2.j("MicroMsg.SilkPlayer", "setMute:%s,mAudioTrack:%s", Boolean.valueOf(z16), this.f216578a);
        this.f216579b = Boolean.valueOf(z16);
        AudioTrack audioTrack = this.f216578a;
        if (audioTrack != null) {
            m2.j("MicroMsg.SilkPlayer", "setMute ret:%s", Integer.valueOf(audioTrack.setVolume(z16 ? 0.0f : 1.0f)));
        }
    }

    @Override // wk.h
    public boolean stop() {
        m2.j("MicroMsg.SilkPlayer", "stop  status:" + this.f216587j, null);
        if (this.f216587j != 1 && this.f216587j != 2) {
            m2.e("MicroMsg.SilkPlayer", "stop  error status:" + this.f216587j, null);
            return false;
        }
        this.f216587j = 3;
        synchronized ("") {
            try {
                try {
                    "".notifyAll();
                    eo.e eVar = this.f216581d;
                    if (eVar != null && this.f216596s) {
                        eVar.a();
                    }
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
                    eo.e eVar2 = this.f216581d;
                    if (eVar2 != null && this.f216596s) {
                        eVar2.a();
                    }
                    return false;
                }
            } catch (Throwable th6) {
                eo.e eVar3 = this.f216581d;
                if (eVar3 != null && this.f216596s) {
                    eVar3.a();
                }
                throw th6;
            }
        }
        return true;
    }

    public e0(Context context, float f16) {
        this(f16);
        this.f216581d = new eo.e(context);
    }
}
