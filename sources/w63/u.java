package w63;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Looper;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public abstract class u implements j {
    public final int A;
    public q3 F;

    /* renamed from: a */
    public i1 f389322a;

    /* renamed from: b */
    public MediaFormat f389323b;

    /* renamed from: c */
    public MediaCodec.BufferInfo f389324c;

    /* renamed from: e */
    public int f389326e;

    /* renamed from: f */
    public int f389327f;

    /* renamed from: g */
    public long f389328g;

    /* renamed from: h */
    public long f389329h;

    /* renamed from: i */
    public int f389330i;

    /* renamed from: q */
    public final boolean f389338q;

    /* renamed from: r */
    public final boolean f389339r;

    /* renamed from: u */
    public boolean f389342u;

    /* renamed from: v */
    public boolean f389343v;

    /* renamed from: x */
    public i f389345x;

    /* renamed from: y */
    public final int f389346y;

    /* renamed from: z */
    public final int f389347z;

    /* renamed from: d */
    public long f389325d = 0;

    /* renamed from: j */
    public boolean f389331j = false;

    /* renamed from: k */
    public boolean f389332k = false;

    /* renamed from: l */
    public h f389333l = null;

    /* renamed from: m */
    public long f389334m = 0;

    /* renamed from: n */
    public final Object f389335n = new Object();

    /* renamed from: o */
    public volatile boolean f389336o = false;

    /* renamed from: p */
    public volatile boolean f389337p = false;

    /* renamed from: s */
    public final q3 f389340s = new q(this, Looper.getMainLooper());

    /* renamed from: t */
    public volatile wk.w f389341t = null;

    /* renamed from: w */
    public final Object f389344w = new byte[0];
    public volatile boolean B = false;
    public long C = 0;
    public long D = -1;
    public boolean E = false;
    public final Runnable G = new r(this);
    public long H = 0;
    public final wk.v I = new s(this);

    public u(int i16, int i17, int i18, x0 x0Var, boolean z16) {
        this.f389338q = true;
        this.f389339r = false;
        this.f389347z = i17;
        this.f389346y = i16;
        this.A = i18;
        if (i18 <= 0) {
            this.A = 1;
        }
        this.f389338q = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_ignore_mediacodec_lock, false);
        this.f389339r = z16;
        m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "create MMSightAACMediaCodecRecorder, audioBitrate: %s, audioSampleRate: %s, audioChannelCount:%s, isUseFFmpegMuxer:%s", Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(this.A), Boolean.valueOf(z16));
    }

    @Override // w63.j
    public int a(h hVar) {
        m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "start, onPcmReady: %s", hVar);
        this.f389333l = hVar;
        int i16 = 0;
        if (this.f389332k) {
            this.f389340s.sendEmptyMessage(0);
        } else {
            if (this.f389341t == null) {
                m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "start, pcmrecorder is null", null);
                return -1;
            }
            if (!this.f389341t.k()) {
                i16 = -1;
            }
        }
        this.C = 0L;
        this.D = -1L;
        return i16;
    }

    @Override // w63.j
    public void b(boolean z16) {
        this.f389332k = z16;
    }

    @Override // w63.j
    public int c(int i16, String str) {
        if (!this.f389332k && this.f389341t != null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f389345x == null);
            m2.e("MicroMsg.MMSightAACMediaCodecRecorder", "call init, before pcmRecorder stop, stopCallback null ? %B", objArr);
            this.f389341t.l();
        }
        if (this.f389322a != null) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = Boolean.valueOf(this.f389345x == null);
            m2.e("MicroMsg.MMSightAACMediaCodecRecorder", "call init, before audioEncoder stop, stopCallback null ? %B", objArr2);
            h();
            i iVar = this.f389345x;
            if (iVar != null) {
                iVar.a();
                this.f389345x = null;
            }
        }
        this.f389342u = false;
        synchronized (this.f389344w) {
            this.f389343v = false;
            this.E = false;
            this.f389345x = null;
        }
        if (!this.f389332k) {
            this.f389341t = new wk.w(this.f389346y, this.A, 5);
            this.f389341t.e(1);
            this.f389341t.g(128);
            this.f389341t.i(true);
            this.f389341t.f392697y = this.I;
        }
        q3 q3Var = this.F;
        if (q3Var == null) {
            m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "create pcm control handler", null);
            this.F = new q3();
        } else if (q3Var.getLooper() != Looper.myLooper()) {
            m2.s("MicroMsg.MMSightAACMediaCodecRecorder", "error pcm control handler looper[%s, %s], recreate handler", this.F.getLooper(), Looper.myLooper());
            this.F = new q3();
        }
        m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "sample rate %d, audio rate %d", Integer.valueOf(this.f389346y), Integer.valueOf(this.f389347z));
        try {
            this.f389324c = new MediaCodec.BufferInfo();
            MediaFormat mediaFormat = new MediaFormat();
            this.f389323b = mediaFormat;
            mediaFormat.setString("mime", "audio/mp4a-latm");
            this.f389323b.setInteger("aac-profile", 2);
            this.f389323b.setInteger("sample-rate", this.f389346y);
            this.f389323b.setInteger("channel-count", this.A);
            this.f389323b.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f389347z);
            this.f389323b.setInteger("max-input-size", this.A * 16384);
            i1 i1VarD = i1.d("audio/mp4a-latm", false);
            this.f389322a = i1VarD;
            i1VarD.a(this.f389323b, null, null, 1);
            this.f389322a.x();
            if (this.f389338q) {
                this.f389336o = false;
                this.f389334m = System.currentTimeMillis();
            } else {
                synchronized (this.f389335n) {
                    this.f389336o = false;
                    this.f389334m = System.currentTimeMillis();
                }
            }
            return 0;
        } catch (Throwable th6) {
            try {
                m2.n("MicroMsg.MMSightAACMediaCodecRecorder", th6, "start aac encoder error: %s", th6.getMessage());
                h();
                m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecAACInitError", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 15L, 1L, false);
                this.f389331j = false;
                return -1;
            } finally {
                this.f389331j = false;
            }
        }
    }

    @Override // w63.j
    public void clear() {
        m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "clear", null);
        h();
        m();
    }

    @Override // w63.j
    public void d() {
        this.f389331j = true;
    }

    @Override // w63.j
    public wk.v e() {
        return this.I;
    }

    @Override // w63.j
    public int f(i iVar) {
        Object[] objArr = new Object[4];
        objArr[0] = Boolean.valueOf(this.f389341t == null);
        objArr[1] = Boolean.valueOf(this.f389345x == null);
        objArr[2] = Boolean.valueOf(iVar == null);
        objArr[3] = Boolean.valueOf(this.f389342u);
        m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "call stop, pcmRecorder null[%B], old stopCallback null[%B]new stopCallback null[%B], pcmMarkStop[%B]", objArr);
        if (this.f389341t == null && !this.f389332k) {
            return -1;
        }
        this.f389342u = true;
        synchronized (this.f389344w) {
            this.f389345x = iVar;
            if (this.f389343v && iVar != null) {
                m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "has stop, directly call stop callback", null);
                iVar.a();
                this.f389345x = null;
            }
        }
        x3.i(new t(this), 500L);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0029 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(boolean r20) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w63.u.g(boolean):void");
    }

    public void h() {
        if (this.f389338q) {
            i();
            return;
        }
        synchronized (this.f389335n) {
            i();
        }
    }

    public final void i() {
        if (this.f389336o || 0 == this.f389334m) {
            return;
        }
        while (this.f389337p) {
            Thread.yield();
        }
        this.f389336o = true;
        try {
            try {
                if (this.f389322a != null) {
                    m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "stop encoder", null);
                    this.f389322a.y();
                    this.f389322a.q();
                    this.f389322a = null;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightAACMediaCodecRecorder", "clear error: %s", e16.getMessage());
            }
        } finally {
            this.f389322a = null;
        }
    }

    public abstract boolean j();

    public abstract void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    public abstract void l(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i16, int i17, int i18);

    public final synchronized void m() {
        if (this.f389341t != null && !this.f389332k) {
            m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "stop pcm recorder", null);
            this.f389341t.l();
            this.f389341t = null;
        }
    }
}
