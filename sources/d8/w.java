package d8;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes15.dex */
public final class w {
    public long A;
    public long B;
    public boolean C;
    public long D;
    public Method E;
    public int F;
    public long G;
    public long H;
    public int I;

    /* renamed from: J */
    public long f208787J;
    public long K;
    public int L;
    public int M;
    public long N;
    public long O;
    public long P;
    public float Q;
    public f[] R;
    public ByteBuffer[] S;
    public ByteBuffer T;
    public ByteBuffer U;
    public byte[] V;
    public int W;
    public int X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a */
    public final d f208788a;

    /* renamed from: a0 */
    public int f208789a0;

    /* renamed from: b */
    public final x f208790b;

    /* renamed from: b0 */
    public boolean f208791b0;

    /* renamed from: c */
    public final e0 f208792c;

    /* renamed from: c0 */
    public boolean f208793c0;

    /* renamed from: d */
    public final f[] f208794d;

    /* renamed from: d0 */
    public long f208795d0;

    /* renamed from: e */
    public final t f208796e;

    /* renamed from: f */
    public final ConditionVariable f208797f = new ConditionVariable(true);

    /* renamed from: g */
    public final long[] f208798g;

    /* renamed from: h */
    public final p f208799h;

    /* renamed from: i */
    public final LinkedList f208800i;

    /* renamed from: j */
    public AudioTrack f208801j;

    /* renamed from: k */
    public int f208802k;

    /* renamed from: l */
    public int f208803l;

    /* renamed from: m */
    public int f208804m;

    /* renamed from: n */
    public int f208805n;

    /* renamed from: o */
    public c f208806o;

    /* renamed from: p */
    public boolean f208807p;

    /* renamed from: q */
    public int f208808q;

    /* renamed from: r */
    public long f208809r;

    /* renamed from: s */
    public c8.y f208810s;

    /* renamed from: t */
    public c8.y f208811t;

    /* renamed from: u */
    public long f208812u;

    /* renamed from: v */
    public long f208813v;

    /* renamed from: w */
    public ByteBuffer f208814w;

    /* renamed from: x */
    public int f208815x;

    /* renamed from: y */
    public int f208816y;

    /* renamed from: z */
    public int f208817z;

    public w(d dVar, f[] fVarArr, t tVar) {
        this.f208788a = dVar;
        this.f208796e = tVar;
        if (j9.d0.f278579a >= 18) {
            try {
                this.E = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        if (j9.d0.f278579a >= 19) {
            this.f208799h = new q();
        } else {
            this.f208799h = new p(null);
        }
        x xVar = new x();
        this.f208790b = xVar;
        e0 e0Var = new e0();
        this.f208792c = e0Var;
        f[] fVarArr2 = new f[fVarArr.length + 3];
        this.f208794d = fVarArr2;
        fVarArr2[0] = new c0();
        fVarArr2[1] = xVar;
        System.arraycopy(fVarArr, 0, fVarArr2, 2, fVarArr.length);
        fVarArr2[fVarArr.length + 2] = e0Var;
        this.f208798g = new long[10];
        this.Q = 1.0f;
        this.M = 0;
        this.f208806o = c.f208702d;
        this.f208789a0 = 0;
        this.f208811t = c8.y.f20619d;
        this.X = -1;
        this.R = new f[0];
        this.S = new ByteBuffer[0];
        this.f208800i = new LinkedList();
    }

    public static int c(String str) {
        str.getClass();
        switch (str) {
            case "audio/vnd.dts":
                return 7;
            case "audio/ac3":
                return 5;
            case "audio/eac3":
                return 6;
            case "audio/vnd.dts.hd":
                return 8;
            default:
                return 0;
        }
    }

    public void a(String str, int i16, int i17, int i18, int i19, int[] iArr) throws IllegalStateException, r {
        int iD;
        boolean zG;
        int iC;
        int i26;
        int i27;
        boolean z16 = !MimeTypes.AUDIO_RAW.equals(str);
        int iC2 = z16 ? c(str) : i18;
        if (z16) {
            iD = iC2;
            zG = false;
            iC = i16;
        } else {
            int i28 = j9.d0.f278579a;
            if (i18 == Integer.MIN_VALUE) {
                i27 = i16 * 3;
            } else if (i18 == 1073741824) {
                i27 = i16 * 4;
            } else if (i18 == 2) {
                i27 = i16 * 2;
            } else {
                if (i18 != 3) {
                    throw new IllegalArgumentException();
                }
                i27 = i16;
            }
            this.F = i27;
            this.f208790b.f208820d = iArr;
            iD = iC2;
            zG = false;
            iC = i16;
            for (f fVar : this.f208794d) {
                try {
                    zG |= fVar.g(i17, iC, iD);
                    if (fVar.a()) {
                        iC = fVar.c();
                        iD = fVar.d();
                    }
                } catch (e e16) {
                    throw new r(e16);
                }
            }
            if (zG) {
                k();
            }
        }
        switch (iC) {
            case 1:
                i26 = 4;
                break;
            case 2:
                i26 = 12;
                break;
            case 3:
                i26 = 28;
                break;
            case 4:
                i26 = 204;
                break;
            case 5:
                i26 = 220;
                break;
            case 6:
                i26 = 252;
                break;
            case 7:
                i26 = s91.b.CTRL_INDEX;
                break;
            case 8:
                i26 = c8.b.f20486a;
                break;
            default:
                throw new r("Unsupported channel count: " + iC);
        }
        int i29 = j9.d0.f278579a;
        if (i29 <= 23 && "foster".equals(j9.d0.f278580b) && "NVIDIA".equals(j9.d0.f278581c)) {
            if (iC == 3 || iC == 5) {
                i26 = 252;
            } else if (iC == 7) {
                i26 = c8.b.f20486a;
            }
        }
        int i36 = (i29 <= 25 && "fugu".equals(j9.d0.f278580b) && z16 && iC == 1) ? 12 : i26;
        if (!zG && g() && this.f208804m == iD && this.f208802k == i17 && this.f208803l == i36) {
            return;
        }
        j();
        this.f208804m = iD;
        this.f208807p = z16;
        this.f208802k = i17;
        this.f208803l = i36;
        if (!z16) {
            iD = 2;
        }
        this.f208805n = iD;
        this.I = iC * 2;
        if (i19 != 0) {
            this.f208808q = i19;
        } else if (!z16) {
            int minBufferSize = AudioTrack.getMinBufferSize(i17, i36, iD);
            j9.a.d(minBufferSize != -2);
            int i37 = minBufferSize * 4;
            int i38 = this.f208802k;
            int i39 = this.I;
            int i46 = ((int) ((250000 * i38) / 1000000)) * i39;
            int iMax = (int) Math.max(minBufferSize, ((750000 * i38) / 1000000) * i39);
            if (i37 < i46) {
                i37 = i46;
            } else if (i37 > iMax) {
                i37 = iMax;
            }
            this.f208808q = i37;
        } else if (iD == 5 || iD == 6) {
            this.f208808q = 20480;
        } else {
            this.f208808q = 49152;
        }
        this.f208809r = z16 ? -9223372036854775807L : ((this.f208808q / this.I) * 1000000) / this.f208802k;
        l(this.f208811t);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0032 -> B:36:0x0012). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() throws d8.v {
        /*
            r9 = this;
            int r0 = r9.X
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L14
            boolean r0 = r9.f208807p
            if (r0 == 0) goto Lf
            d8.f[] r0 = r9.R
            int r0 = r0.length
            goto L10
        Lf:
            r0 = r2
        L10:
            r9.X = r0
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            int r4 = r9.X
            d8.f[] r5 = r9.R
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L38
            r4 = r5[r4]
            if (r0 == 0) goto L28
            r4.e()
        L28:
            r9.i(r7)
            boolean r0 = r4.h()
            if (r0 != 0) goto L32
            return r2
        L32:
            int r0 = r9.X
            int r0 = r0 + r1
            r9.X = r0
            goto L12
        L38:
            java.nio.ByteBuffer r0 = r9.U
            if (r0 == 0) goto L44
            r9.n(r0, r7)
            java.nio.ByteBuffer r0 = r9.U
            if (r0 == 0) goto L44
            return r2
        L44:
            r9.X = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.w.b():boolean");
    }

    public final long d() {
        return this.f208807p ? this.K : this.f208787J / this.I;
    }

    public boolean e(ByteBuffer byteBuffer, long j16) throws IllegalStateException, v, s {
        int i16;
        int i17;
        int i18;
        AudioTrack audioTrack;
        int i19;
        AudioAttributes audioAttributesBuild;
        ByteBuffer byteBuffer2 = this.T;
        j9.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        boolean zG = g();
        p pVar = this.f208799h;
        t tVar = this.f208796e;
        if (!zG) {
            this.f208797f.block();
            if (j9.d0.f278579a >= 21) {
                if (this.f208791b0) {
                    audioAttributesBuild = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
                } else {
                    c cVar = this.f208806o;
                    if (cVar.f208705c == null) {
                        cVar.f208705c = new AudioAttributes.Builder().setContentType(cVar.f208703a).setFlags(0).setUsage(cVar.f208704b).build();
                    }
                    audioAttributesBuild = cVar.f208705c;
                }
                AudioAttributes audioAttributes = audioAttributesBuild;
                AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.f208803l).setEncoding(this.f208805n).setSampleRate(this.f208802k).build();
                int i26 = this.f208789a0;
                audioTrack = new AudioTrack(audioAttributes, audioFormatBuild, this.f208808q, 1, i26 != 0 ? i26 : 0);
            } else {
                int i27 = this.f208806o.f208704b;
                if (i27 != 13) {
                    switch (i27) {
                        case 2:
                            i18 = 0;
                            break;
                        case 3:
                            i19 = 8;
                            i18 = i19;
                            break;
                        case 4:
                            i19 = 4;
                            i18 = i19;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i19 = 5;
                            i18 = i19;
                            break;
                        case 6:
                            i19 = 2;
                            i18 = i19;
                            break;
                        default:
                            i19 = 3;
                            i18 = i19;
                            break;
                    }
                } else {
                    i18 = 1;
                }
                audioTrack = this.f208789a0 == 0 ? new AudioTrack(i18, this.f208802k, this.f208803l, this.f208805n, this.f208808q, 1) : new AudioTrack(i18, this.f208802k, this.f208803l, this.f208805n, this.f208808q, 1, this.f208789a0);
            }
            int state = audioTrack.getState();
            if (state != 1) {
                try {
                    audioTrack.release();
                } catch (Exception unused) {
                }
                throw new s(state, this.f208802k, this.f208803l, this.f208808q);
            }
            this.f208801j = audioTrack;
            int audioSessionId = audioTrack.getAudioSessionId();
            if (this.f208789a0 != audioSessionId) {
                this.f208789a0 = audioSessionId;
                m mVar = ((a0) tVar).f208695a.X;
                if (mVar.f208768b != null) {
                    mVar.f208767a.post(new l(mVar, audioSessionId));
                }
            }
            pVar.d(this.f208801j, h());
            m();
            this.f208793c0 = false;
            if (this.Z) {
                this.Z = true;
                if (g()) {
                    this.O = System.nanoTime() / 1000;
                    this.f208801j.play();
                }
            }
        }
        if (h()) {
            if (this.f208801j.getPlayState() == 2) {
                this.f208793c0 = false;
                return false;
            }
            if (this.f208801j.getPlayState() == 1 && pVar.a() != 0) {
                return false;
            }
        }
        boolean z16 = this.f208793c0;
        boolean zF = f();
        this.f208793c0 = zF;
        if (z16 && !zF && this.f208801j.getPlayState() != 1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f208795d0;
            int i28 = this.f208808q;
            long jB = c8.b.b(this.f208809r);
            m mVar2 = ((a0) tVar).f208695a.X;
            if (mVar2.f208768b != null) {
                mVar2.f208767a.post(new j(mVar2, i28, jB, jElapsedRealtime));
            }
        }
        if (this.T == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (this.f208807p && this.L == 0) {
                int i29 = this.f208805n;
                if (i29 == 7 || i29 == 8) {
                    int iPosition = byteBuffer.position();
                    i17 = ((((byteBuffer.get(iPosition + 5) & 252) >> 2) | ((byteBuffer.get(iPosition + 4) & 1) << 6)) + 1) * 32;
                } else if (i29 == 5) {
                    i17 = wb.CTRL_INDEX;
                } else {
                    if (i29 != 6) {
                        throw new IllegalStateException("Unexpected audio encoding: " + i29);
                    }
                    i17 = (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? a.f208689a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
                }
                this.L = i17;
            }
            if (this.f208810s != null) {
                if (!b()) {
                    return false;
                }
                this.f208800i.add(new u(this.f208810s, Math.max(0L, j16), (d() * 1000000) / this.f208802k, null));
                this.f208810s = null;
                k();
            }
            int i36 = this.M;
            if (i36 == 0) {
                this.N = Math.max(0L, j16);
                this.M = 1;
            } else {
                long j17 = this.N + (((this.f208807p ? this.H : this.G / this.F) * 1000000) / this.f208802k);
                if (i36 != 1 || Math.abs(j17 - j16) <= 200000) {
                    i16 = 2;
                } else {
                    i16 = 2;
                    this.M = 2;
                }
                if (this.M == i16) {
                    this.N += j16 - j17;
                    this.M = 1;
                    b0 b0Var = ((a0) tVar).f208695a;
                    b0Var.getClass();
                    b0Var.f208699q1 = true;
                }
            }
            if (this.f208807p) {
                this.H += this.L;
            } else {
                this.G += byteBuffer.remaining();
            }
            this.T = byteBuffer;
        }
        if (this.f208807p) {
            n(this.T, j16);
        } else {
            i(j16);
        }
        if (this.T.hasRemaining()) {
            return false;
        }
        this.T = null;
        return true;
    }

    public boolean f() {
        if (!g()) {
            return false;
        }
        if (d() <= this.f208799h.a()) {
            if (!(h() && this.f208801j.getPlayState() == 2 && this.f208801j.getPlaybackHeadPosition() == 0)) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        return this.f208801j != null;
    }

    public final boolean h() {
        int i16;
        return j9.d0.f278579a < 23 && ((i16 = this.f208805n) == 5 || i16 == 6);
    }

    public final void i(long j16) throws v {
        ByteBuffer byteBuffer;
        int length = this.R.length;
        int i16 = length;
        while (i16 >= 0) {
            if (i16 > 0) {
                byteBuffer = this.S[i16 - 1];
            } else {
                byteBuffer = this.T;
                if (byteBuffer == null) {
                    byteBuffer = f.f208750a;
                }
            }
            if (i16 == length) {
                n(byteBuffer, j16);
            } else {
                f fVar = this.R[i16];
                fVar.b(byteBuffer);
                ByteBuffer byteBufferF = fVar.f();
                this.S[i16] = byteBufferF;
                if (byteBufferF.hasRemaining()) {
                    i16++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i16--;
            }
        }
    }

    public void j() throws IllegalStateException {
        if (g()) {
            this.G = 0L;
            this.H = 0L;
            this.f208787J = 0L;
            this.K = 0L;
            this.L = 0;
            c8.y yVar = this.f208810s;
            LinkedList linkedList = this.f208800i;
            if (yVar != null) {
                this.f208811t = yVar;
                this.f208810s = null;
            } else if (!linkedList.isEmpty()) {
                this.f208811t = ((u) linkedList.getLast()).f208784a;
            }
            linkedList.clear();
            this.f208812u = 0L;
            this.f208813v = 0L;
            this.T = null;
            this.U = null;
            int i16 = 0;
            while (true) {
                f[] fVarArr = this.R;
                if (i16 >= fVarArr.length) {
                    break;
                }
                f fVar = fVarArr[i16];
                fVar.flush();
                this.S[i16] = fVar.f();
                i16++;
            }
            this.Y = false;
            this.X = -1;
            this.f208814w = null;
            this.f208815x = 0;
            this.M = 0;
            this.P = 0L;
            this.A = 0L;
            this.f208817z = 0;
            this.f208816y = 0;
            this.B = 0L;
            this.C = false;
            this.D = 0L;
            if (this.f208801j.getPlayState() == 3) {
                this.f208801j.pause();
            }
            AudioTrack audioTrack = this.f208801j;
            this.f208801j = null;
            this.f208799h.d(null, false);
            this.f208797f.close();
            new o(this, audioTrack).start();
        }
    }

    public final void k() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f208794d) {
            if (fVar.a()) {
                arrayList.add(fVar);
            } else {
                fVar.flush();
            }
        }
        int size = arrayList.size();
        this.R = (f[]) arrayList.toArray(new f[size]);
        this.S = new ByteBuffer[size];
        for (int i16 = 0; i16 < size; i16++) {
            f fVar2 = this.R[i16];
            fVar2.flush();
            this.S[i16] = fVar2.f();
        }
    }

    public c8.y l(c8.y yVar) {
        if (this.f208807p) {
            c8.y yVar2 = c8.y.f20619d;
            this.f208811t = yVar2;
            return yVar2;
        }
        float f16 = yVar.f20620a;
        e0 e0Var = this.f208792c;
        e0Var.getClass();
        int i16 = j9.d0.f278579a;
        float fMax = Math.max(0.1f, Math.min(f16, 8.0f));
        e0Var.f208742e = fMax;
        float f17 = yVar.f20621b;
        e0Var.f208743f = Math.max(0.1f, Math.min(f17, 8.0f));
        c8.y yVar3 = new c8.y(fMax, f17);
        c8.y yVar4 = this.f208810s;
        if (yVar4 == null) {
            LinkedList linkedList = this.f208800i;
            yVar4 = !linkedList.isEmpty() ? ((u) linkedList.getLast()).f208784a : this.f208811t;
        }
        if (!yVar3.equals(yVar4)) {
            if (g()) {
                this.f208810s = yVar3;
            } else {
                this.f208811t = yVar3;
            }
        }
        return this.f208811t;
    }

    public final void m() {
        if (g()) {
            if (j9.d0.f278579a >= 21) {
                this.f208801j.setVolume(this.Q);
                return;
            }
            AudioTrack audioTrack = this.f208801j;
            float f16 = this.Q;
            audioTrack.setStereoVolume(f16, f16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(java.nio.ByteBuffer r9, long r10) throws d8.v {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.w.n(java.nio.ByteBuffer, long):boolean");
    }
}
