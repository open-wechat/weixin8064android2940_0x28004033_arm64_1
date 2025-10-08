package o8;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import c8.s;
import com.google.android.exoplayer2.Format;
import j9.d0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public abstract class c extends c8.a {
    public static final byte[] W;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public ByteBuffer[] G;
    public ByteBuffer[] H;
    public long I;

    /* renamed from: J */
    public int f317265J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public e8.f V;

    /* renamed from: o */
    public final e f317266o;

    /* renamed from: p */
    public final e8.g f317267p;

    /* renamed from: q */
    public final e8.g f317268q;

    /* renamed from: r */
    public final s f317269r;

    /* renamed from: s */
    public final List f317270s;

    /* renamed from: t */
    public final MediaCodec.BufferInfo f317271t;

    /* renamed from: u */
    public Format f317272u;

    /* renamed from: v */
    public MediaCodec f317273v;

    /* renamed from: w */
    public a f317274w;

    /* renamed from: x */
    public int f317275x;

    /* renamed from: y */
    public boolean f317276y;

    /* renamed from: z */
    public boolean f317277z;

    static {
        int i16 = d0.f278579a;
        byte[] bArr = new byte[38];
        for (int i17 = 0; i17 < 38; i17++) {
            int i18 = i17 * 2;
            bArr[i17] = (byte) ((Character.digit("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78".charAt(i18), 16) << 4) + Character.digit("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78".charAt(i18 + 1), 16));
        }
        W = bArr;
    }

    public c(int i16, e eVar, f8.b bVar, boolean z16) {
        super(i16);
        j9.a.d(d0.f278579a >= 16);
        eVar.getClass();
        this.f317266o = eVar;
        this.f317267p = new e8.g(0);
        this.f317268q = new e8.g(0);
        this.f317269r = new s();
        this.f317270s = new ArrayList();
        this.f317271t = new MediaCodec.BufferInfo();
        this.N = 0;
        this.P = 0;
    }

    public abstract void A(String str, long j16, long j17);

    /* JADX WARN: Removed duplicated region for block: B:59:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B(com.google.android.exoplayer2.Format r5) throws c8.e, java.io.IOException {
        /*
            r4 = this;
            com.google.android.exoplayer2.Format r0 = r4.f317272u
            r4.f317272u = r5
            com.google.android.exoplayer2.drm.DrmInitData r5 = r5.f25712o
            if (r0 != 0) goto La
            r1 = 0
            goto Lc
        La:
            com.google.android.exoplayer2.drm.DrmInitData r1 = r0.f25712o
        Lc:
            boolean r5 = j9.d0.a(r5, r1)
            r1 = 1
            r5 = r5 ^ r1
            if (r5 == 0) goto L29
            com.google.android.exoplayer2.Format r5 = r4.f317272u
            com.google.android.exoplayer2.drm.DrmInitData r5 = r5.f25712o
            if (r5 != 0) goto L1b
            goto L29
        L1b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r5.<init>(r0)
            int r0 = r4.f20480f
            c8.e r5 = c8.e.a(r5, r0)
            throw r5
        L29:
            android.media.MediaCodec r5 = r4.f317273v
            if (r5 == 0) goto L57
            o8.a r2 = r4.f317274w
            boolean r2 = r2.f317256b
            com.google.android.exoplayer2.Format r3 = r4.f317272u
            boolean r5 = r4.w(r5, r2, r0, r3)
            if (r5 == 0) goto L57
            r4.M = r1
            r4.N = r1
            int r5 = r4.f317275x
            r2 = 2
            if (r5 == r2) goto L54
            if (r5 != r1) goto L53
            com.google.android.exoplayer2.Format r5 = r4.f317272u
            int r2 = r5.f25713p
            int r3 = r0.f25713p
            if (r2 != r3) goto L53
            int r5 = r5.f25714q
            int r0 = r0.f25714q
            if (r5 != r0) goto L53
            goto L54
        L53:
            r1 = 0
        L54:
            r4.E = r1
            goto L64
        L57:
            boolean r5 = r4.Q
            if (r5 == 0) goto L5e
            r4.P = r1
            goto L64
        L5e:
            r4.H()
            r4.z()
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.c.B(com.google.android.exoplayer2.Format):void");
    }

    public abstract void D(MediaCodec mediaCodec, MediaFormat mediaFormat);

    public void E(e8.g gVar) {
    }

    public final void F() throws c8.e, IOException {
        if (this.P == 2) {
            H();
            z();
        } else {
            this.T = true;
            I();
        }
    }

    public abstract boolean G(long j16, long j17, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i16, int i17, long j18, boolean z16);

    public void H() {
        this.I = -9223372036854775807L;
        this.f317265J = -1;
        this.K = -1;
        this.L = false;
        ((ArrayList) this.f317270s).clear();
        this.G = null;
        this.H = null;
        this.f317274w = null;
        this.M = false;
        this.Q = false;
        this.f317276y = false;
        this.f317277z = false;
        this.f317275x = 0;
        this.A = false;
        this.B = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.R = false;
        this.N = 0;
        this.P = 0;
        this.f317267p.f219617f = null;
        MediaCodec mediaCodec = this.f317273v;
        if (mediaCodec != null) {
            this.V.f219610b++;
            try {
                mediaCodec.stop();
                try {
                    this.f317273v.release();
                } finally {
                }
            } catch (Throwable th6) {
                try {
                    this.f317273v.release();
                    throw th6;
                } finally {
                }
            }
        }
    }

    public void I() {
    }

    public boolean J(a aVar) {
        return true;
    }

    public abstract int K(e eVar, Format format);

    @Override // c8.c0
    public final int c(Format format) throws c8.e {
        try {
            int iK = K(this.f317266o, format);
            if ((iK & 7) > 2) {
                return !(format.f25712o == null) ? (iK & (-8)) | 2 : iK;
            }
            return iK;
        } catch (h e16) {
            throw c8.e.a(e16, this.f20480f);
        }
    }

    @Override // c8.a, c8.c0
    public final int g() {
        return 8;
    }

    @Override // c8.b0
    public boolean h() {
        return this.T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:318:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0182 A[PHI: r14
  0x0182: PHI (r14v3 boolean) = (r14v4 boolean), (r14v6 boolean), (r14v6 boolean) binds: [B:319:0x0179, B:316:0x0159, B:317:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0185 A[LOOP:0: B:251:0x0044->B:323:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x018b A[EDGE_INSN: B:454:0x018b->B:324:0x018b BREAK  A[LOOP:0: B:251:0x0044->B:323:0x0185], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // c8.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(long r33, long r35) throws c8.e, android.media.MediaCodec.CryptoException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 943
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.c.i(long, long):void");
    }

    @Override // c8.b0
    public boolean isReady() {
        if (this.f317272u != null) {
            if ((this.f20484m ? this.f20485n : this.f20482h.isReady()) || this.K >= 0 || (this.I != -9223372036854775807L && SystemClock.elapsedRealtime() < this.I)) {
                return true;
            }
        }
        return false;
    }

    @Override // c8.a
    public void p(long j16, boolean z16) throws c8.e, IOException {
        this.S = false;
        this.T = false;
        if (this.f317273v != null) {
            this.I = -9223372036854775807L;
            this.f317265J = -1;
            this.K = -1;
            this.U = true;
            this.L = false;
            ((ArrayList) this.f317270s).clear();
            this.E = false;
            this.F = false;
            if (this.f317277z || ((this.B && this.R) || this.P != 0)) {
                H();
                z();
            } else {
                this.f317273v.flush();
                this.Q = false;
            }
            if (!this.M || this.f317272u == null) {
                return;
            }
            this.N = 1;
        }
    }

    public boolean w(MediaCodec mediaCodec, boolean z16, Format format, Format format2) {
        return false;
    }

    public abstract void x(a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto);

    public a y(e eVar, Format format, boolean z16) {
        String str = format.f25709i;
        ((d) eVar).getClass();
        return l.b(str, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z() throws c8.e, java.io.IOException {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.c.z():void");
    }
}
