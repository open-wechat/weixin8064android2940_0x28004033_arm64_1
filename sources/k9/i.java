package k9;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.DummySurface;
import com.tencent.tavkit.component.TAVPlayer;
import j9.d0;
import java.io.IOException;
import java.util.List;

/* loaded from: classes13.dex */
public class i extends o8.c {
    public static final int[] P1 = {1920, 1600, 1440, 1280, TAVPlayer.VIDEO_PLAYER_HEIGHT, p61.q.CTRL_INDEX, 640, TAVPlayer.VIDEO_PLAYER_WIDTH, 480};
    public int A1;
    public float B1;
    public int C1;
    public int D1;
    public int E1;
    public float F1;
    public int G1;
    public int H1;
    public int I1;
    public float J1;
    public boolean K1;
    public int L1;
    public h M1;
    public long N1;
    public int O1;
    public final Context X;
    public final k Y;
    public final s Z;

    /* renamed from: l1, reason: collision with root package name */
    public final long[] f287740l1;

    /* renamed from: p0, reason: collision with root package name */
    public final long f287741p0;

    /* renamed from: p1, reason: collision with root package name */
    public Format[] f287742p1;

    /* renamed from: q1, reason: collision with root package name */
    public g f287743q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f287744r1;

    /* renamed from: s1, reason: collision with root package name */
    public Surface f287745s1;

    /* renamed from: t1, reason: collision with root package name */
    public Surface f287746t1;

    /* renamed from: u1, reason: collision with root package name */
    public int f287747u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f287748v1;

    /* renamed from: w1, reason: collision with root package name */
    public long f287749w1;

    /* renamed from: x0, reason: collision with root package name */
    public final int f287750x0;

    /* renamed from: x1, reason: collision with root package name */
    public long f287751x1;

    /* renamed from: y0, reason: collision with root package name */
    public final boolean f287752y0;

    /* renamed from: y1, reason: collision with root package name */
    public int f287753y1;

    /* renamed from: z1, reason: collision with root package name */
    public int f287754z1;

    public i(Context context, o8.e eVar, long j16, f8.b bVar, boolean z16, Handler handler, t tVar, int i16) {
        super(2, eVar, bVar, z16);
        this.f287741p0 = j16;
        this.f287750x0 = i16;
        this.X = context.getApplicationContext();
        this.Y = new k(context);
        this.Z = new s(handler, tVar);
        this.f287752y0 = d0.f278579a <= 22 && "foster".equals(d0.f278580b) && "NVIDIA".equals(d0.f278581c);
        this.f287740l1 = new long[10];
        this.N1 = -9223372036854775807L;
        this.f287749w1 = -9223372036854775807L;
        this.C1 = -1;
        this.D1 = -1;
        this.F1 = -1.0f;
        this.B1 = -1.0f;
        this.f287747u1 = 1;
        this.G1 = -1;
        this.H1 = -1;
        this.J1 = -1.0f;
        this.I1 = -1;
    }

    public static boolean L(boolean z16, Format format, Format format2) {
        if (!format.f25709i.equals(format2.f25709i)) {
            return false;
        }
        int i16 = format.f25716s;
        if (i16 == -1) {
            i16 = 0;
        }
        int i17 = format2.f25716s;
        if (i17 == -1) {
            i17 = 0;
        }
        if (i16 == i17) {
            return z16 || (format.f25713p == format2.f25713p && format.f25714q == format2.f25714q);
        }
        return false;
    }

    public static int N(Format format) {
        if (format.f25710m == -1) {
            return O(format.f25709i, format.f25713p, format.f25714q);
        }
        List list = format.f25711n;
        int size = list.size();
        int length = 0;
        for (int i16 = 0; i16 < size; i16++) {
            length += ((byte[]) list.get(i16)).length;
        }
        return format.f25710m + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int O(java.lang.String r5, int r6, int r7) {
        /*
            r0 = -1
            if (r6 == r0) goto L84
            if (r7 != r0) goto L7
            goto L84
        L7:
            r5.getClass()
            int r1 = r5.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            switch(r1) {
                case -1664118616: goto L52;
                case -1662541442: goto L46;
                case 1187890754: goto L3a;
                case 1331836730: goto L2e;
                case 1599127256: goto L22;
                case 1599127257: goto L16;
                default: goto L14;
            }
        L14:
            r5 = r0
            goto L5d
        L16:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L20
            goto L14
        L20:
            r5 = 5
            goto L5d
        L22:
            java.lang.String r1 = "video/x-vnd.on2.vp8"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L2c
            goto L14
        L2c:
            r5 = r2
            goto L5d
        L2e:
            java.lang.String r1 = "video/avc"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L38
            goto L14
        L38:
            r5 = r3
            goto L5d
        L3a:
            java.lang.String r1 = "video/mp4v-es"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L44
            goto L14
        L44:
            r5 = r4
            goto L5d
        L46:
            java.lang.String r1 = "video/hevc"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L50
            goto L14
        L50:
            r5 = 1
            goto L5d
        L52:
            java.lang.String r1 = "video/3gpp"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L5c
            goto L14
        L5c:
            r5 = 0
        L5d:
            switch(r5) {
                case 0: goto L7e;
                case 1: goto L7c;
                case 2: goto L7e;
                case 3: goto L61;
                case 4: goto L7e;
                case 5: goto L7c;
                default: goto L60;
            }
        L60:
            return r0
        L61:
            java.lang.String r5 = "BRAVIA 4K 2015"
            java.lang.String r1 = j9.d0.f278582d
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L6c
            return r0
        L6c:
            int r6 = r6 + 16
            int r6 = r6 + r0
            int r6 = r6 / 16
            int r7 = r7 + 16
            int r7 = r7 + r0
            int r7 = r7 / 16
            int r6 = r6 * r7
            int r6 = r6 * 16
            int r6 = r6 * 16
            goto L7f
        L7c:
            int r6 = r6 * r7
            goto L80
        L7e:
            int r6 = r6 * r7
        L7f:
            r2 = r4
        L80:
            int r6 = r6 * r3
            int r2 = r2 * r4
            int r6 = r6 / r2
            return r6
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.i.O(java.lang.String, int, int):int");
    }

    @Override // o8.c
    public void A(String str, long j16, long j17) {
        s sVar = this.Z;
        if (sVar.f287792b != null) {
            sVar.f287791a.post(new m(sVar, str, j16, j17));
        }
        String str2 = d0.f278580b;
        this.f287744r1 = (("deb".equals(str2) || "flo".equals(str2)) && "OMX.qcom.video.decoder.avc".equals(str)) || ("tcl_eu".equals(str2) && "OMX.MTK.VIDEO.DECODER.AVC".equals(str));
    }

    @Override // o8.c
    public void B(Format format) throws c8.e, IOException {
        super.B(format);
        s sVar = this.Z;
        if (sVar.f287792b != null) {
            sVar.f287791a.post(new n(sVar, format));
        }
        float f16 = format.f25717t;
        if (f16 == -1.0f) {
            f16 = 1.0f;
        }
        this.B1 = f16;
        int i16 = format.f25716s;
        if (i16 == -1) {
            i16 = 0;
        }
        this.A1 = i16;
    }

    @Override // o8.c
    public void D(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        boolean z16 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        this.C1 = z16 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer = z16 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        this.D1 = integer;
        float f16 = this.B1;
        this.F1 = f16;
        if (d0.f278579a >= 21) {
            int i16 = this.A1;
            if (i16 == 90 || i16 == 270) {
                int i17 = this.C1;
                this.C1 = integer;
                this.D1 = i17;
                this.F1 = 1.0f / f16;
            }
        } else {
            this.E1 = this.A1;
        }
        mediaCodec.setVideoScalingMode(this.f287747u1);
    }

    @Override // o8.c
    public void E(e8.g gVar) {
        if (d0.f278579a >= 23 || !this.K1) {
            return;
        }
        Q();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018d  */
    @Override // o8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G(long r25, long r27, android.media.MediaCodec r29, java.nio.ByteBuffer r30, int r31, int r32, long r33, boolean r35) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.i.G(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean):boolean");
    }

    @Override // o8.c
    public void H() {
        try {
            super.H();
            Surface surface = this.f287746t1;
            if (surface != null) {
                if (this.f287745s1 == surface) {
                    this.f287745s1 = null;
                }
                surface.release();
                this.f287746t1 = null;
            }
        } catch (Throwable th6) {
            if (this.f287746t1 != null) {
                Surface surface2 = this.f287745s1;
                Surface surface3 = this.f287746t1;
                if (surface2 == surface3) {
                    this.f287745s1 = null;
                }
                surface3.release();
                this.f287746t1 = null;
            }
            throw th6;
        }
    }

    @Override // o8.c
    public boolean J(o8.a aVar) {
        return this.f287745s1 != null || S(aVar.f317258d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014d  */
    @Override // o8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int K(o8.e r13, com.google.android.exoplayer2.Format r14) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.i.K(o8.e, com.google.android.exoplayer2.Format):int");
    }

    public final void M() {
        MediaCodec mediaCodec;
        this.f287748v1 = false;
        if (d0.f278579a < 23 || !this.K1 || (mediaCodec = this.f317273v) == null) {
            return;
        }
        this.M1 = new h(this, mediaCodec, null);
    }

    public final void P() {
        if (this.f287753y1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = jElapsedRealtime - this.f287751x1;
            int i16 = this.f287753y1;
            s sVar = this.Z;
            if (sVar.f287792b != null) {
                sVar.f287791a.post(new o(sVar, i16, j16));
            }
            this.f287753y1 = 0;
            this.f287751x1 = jElapsedRealtime;
        }
    }

    public void Q() {
        if (this.f287748v1) {
            return;
        }
        this.f287748v1 = true;
        Surface surface = this.f287745s1;
        s sVar = this.Z;
        if (sVar.f287792b != null) {
            sVar.f287791a.post(new q(sVar, surface));
        }
    }

    public final void R() {
        int i16 = this.C1;
        if (i16 == -1 && this.D1 == -1) {
            return;
        }
        if (this.G1 == i16 && this.H1 == this.D1 && this.I1 == this.E1 && this.J1 == this.F1) {
            return;
        }
        int i17 = this.D1;
        int i18 = this.E1;
        float f16 = this.F1;
        s sVar = this.Z;
        if (sVar.f287792b != null) {
            sVar.f287791a.post(new p(sVar, i16, i17, i18, f16));
        }
        this.G1 = this.C1;
        this.H1 = this.D1;
        this.I1 = this.E1;
        this.J1 = this.F1;
    }

    public final boolean S(boolean z16) {
        return d0.f278579a >= 23 && !this.K1 && (!z16 || DummySurface.a(this.X));
    }

    @Override // c8.a, c8.g
    public void b(int i16, Object obj) throws c8.e, IOException {
        if (i16 != 1) {
            if (i16 == 4) {
                int iIntValue = ((Integer) obj).intValue();
                this.f287747u1 = iIntValue;
                MediaCodec mediaCodec = this.f317273v;
                if (mediaCodec != null) {
                    mediaCodec.setVideoScalingMode(iIntValue);
                    return;
                }
                return;
            }
            return;
        }
        Surface surfaceB = (Surface) obj;
        if (surfaceB == null) {
            Surface surface = this.f287746t1;
            if (surface != null) {
                surfaceB = surface;
            } else {
                o8.a aVar = this.f317274w;
                if (aVar != null) {
                    boolean z16 = aVar.f317258d;
                    if (S(z16)) {
                        surfaceB = DummySurface.b(this.X, z16);
                        this.f287746t1 = surfaceB;
                    }
                }
            }
        }
        Surface surface2 = this.f287745s1;
        s sVar = this.Z;
        if (surface2 == surfaceB) {
            if (surfaceB == null || surfaceB == this.f287746t1) {
                return;
            }
            int i17 = this.G1;
            if (i17 != -1 || this.H1 != -1) {
                int i18 = this.H1;
                int i19 = this.I1;
                float f16 = this.J1;
                if (sVar.f287792b != null) {
                    sVar.f287791a.post(new p(sVar, i17, i18, i19, f16));
                }
            }
            if (this.f287748v1) {
                Surface surface3 = this.f287745s1;
                if (sVar.f287792b != null) {
                    sVar.f287791a.post(new q(sVar, surface3));
                    return;
                }
                return;
            }
            return;
        }
        this.f287745s1 = surfaceB;
        int i26 = this.f20481g;
        if (i26 == 1 || i26 == 2) {
            MediaCodec mediaCodec2 = this.f317273v;
            if (d0.f278579a < 23 || mediaCodec2 == null || surfaceB == null || this.f287744r1) {
                H();
                z();
            } else {
                mediaCodec2.setOutputSurface(surfaceB);
            }
        }
        if (surfaceB == null || surfaceB == this.f287746t1) {
            this.G1 = -1;
            this.H1 = -1;
            this.J1 = -1.0f;
            this.I1 = -1;
            M();
            return;
        }
        int i27 = this.G1;
        if (i27 != -1 || this.H1 != -1) {
            int i28 = this.H1;
            int i29 = this.I1;
            float f17 = this.J1;
            if (sVar.f287792b != null) {
                sVar.f287791a.post(new p(sVar, i27, i28, i29, f17));
            }
        }
        M();
        if (i26 == 2) {
            long j16 = this.f287741p0;
            this.f287749w1 = j16 > 0 ? SystemClock.elapsedRealtime() + j16 : -9223372036854775807L;
        }
    }

    @Override // o8.c, c8.b0
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.f287748v1 || (((surface = this.f287746t1) != null && this.f287745s1 == surface) || this.f317273v == null || this.K1))) {
            this.f287749w1 = -9223372036854775807L;
            return true;
        }
        if (this.f287749w1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f287749w1) {
            return true;
        }
        this.f287749w1 = -9223372036854775807L;
        return false;
    }

    @Override // c8.a
    public void m() {
        this.C1 = -1;
        this.D1 = -1;
        this.F1 = -1.0f;
        this.B1 = -1.0f;
        this.N1 = -9223372036854775807L;
        this.O1 = 0;
        this.G1 = -1;
        this.H1 = -1;
        this.J1 = -1.0f;
        this.I1 = -1;
        M();
        k kVar = this.Y;
        if (kVar.f287761b) {
            kVar.f287760a.f287757e.sendEmptyMessage(2);
        }
        this.M1 = null;
        this.K1 = false;
        try {
            this.f317272u = null;
            H();
            synchronized (this.V) {
            }
            s sVar = this.Z;
            e8.f fVar = this.V;
            if (sVar.f287792b != null) {
                sVar.f287791a.post(new r(sVar, fVar));
            }
        } catch (Throwable th6) {
            synchronized (this.V) {
                s sVar2 = this.Z;
                e8.f fVar2 = this.V;
                if (sVar2.f287792b != null) {
                    sVar2.f287791a.post(new r(sVar2, fVar2));
                }
                throw th6;
            }
        }
    }

    @Override // c8.a
    public void o(boolean z16) {
        e8.f fVar = new e8.f();
        this.V = fVar;
        int i16 = this.f20479e.f20497a;
        this.L1 = i16;
        this.K1 = i16 != 0;
        s sVar = this.Z;
        if (sVar.f287792b != null) {
            sVar.f287791a.post(new l(sVar, fVar));
        }
        k kVar = this.Y;
        kVar.f287767h = false;
        if (kVar.f287761b) {
            kVar.f287760a.f287757e.sendEmptyMessage(1);
        }
    }

    @Override // o8.c, c8.a
    public void p(long j16, boolean z16) throws c8.e, IOException {
        super.p(j16, z16);
        M();
        this.f287754z1 = 0;
        int i16 = this.O1;
        if (i16 != 0) {
            this.N1 = this.f287740l1[i16 - 1];
            this.O1 = 0;
        }
        if (!z16) {
            this.f287749w1 = -9223372036854775807L;
        } else {
            long j17 = this.f287741p0;
            this.f287749w1 = j17 > 0 ? SystemClock.elapsedRealtime() + j17 : -9223372036854775807L;
        }
    }

    @Override // c8.a
    public void r() {
        this.f287753y1 = 0;
        this.f287751x1 = SystemClock.elapsedRealtime();
    }

    @Override // c8.a
    public void t() {
        this.f287749w1 = -9223372036854775807L;
        P();
    }

    @Override // c8.a
    public void u(Format[] formatArr, long j16) {
        this.f287742p1 = formatArr;
        if (this.N1 == -9223372036854775807L) {
            this.N1 = j16;
            return;
        }
        int i16 = this.O1;
        long[] jArr = this.f287740l1;
        if (i16 == jArr.length) {
            long j17 = jArr[i16 - 1];
        } else {
            this.O1 = i16 + 1;
        }
        jArr[this.O1 - 1] = j16;
    }

    @Override // o8.c
    public boolean w(MediaCodec mediaCodec, boolean z16, Format format, Format format2) {
        if (L(z16, format, format2)) {
            g gVar = this.f287743q1;
            if (format2.f25713p <= gVar.f287736a && format2.f25714q <= gVar.f287737b && N(format2) <= this.f287743q1.f287738c) {
                return true;
            }
        }
        return false;
    }

    @Override // o8.c
    public void x(o8.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        g gVar;
        Point point;
        int i16;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Format[] formatArr = this.f287742p1;
        int iMax = format.f25713p;
        int iN = N(format);
        int length = formatArr.length;
        int i17 = format.f25714q;
        if (length == 1) {
            gVar = new g(iMax, i17, iN);
        } else {
            int iMax2 = i17;
            boolean z16 = false;
            for (Format format2 : formatArr) {
                if (L(aVar.f317256b, format, format2)) {
                    int i18 = format2.f25714q;
                    int i19 = format2.f25713p;
                    z16 |= i19 == -1 || i18 == -1;
                    iMax = Math.max(iMax, i19);
                    iMax2 = Math.max(iMax2, i18);
                    iN = Math.max(iN, N(format2));
                }
            }
            if (z16) {
                int i26 = format.f25713p;
                boolean z17 = i17 > i26;
                int i27 = z17 ? i17 : i26;
                if (z17) {
                    i17 = i26;
                }
                float f16 = i17 / i27;
                int[] iArr = P1;
                int i28 = 0;
                while (i28 < 9) {
                    int i29 = iArr[i28];
                    int i36 = (int) (i29 * f16);
                    if (i29 <= i27 || i36 <= i17) {
                        break;
                    }
                    float f17 = f16;
                    if (d0.f278579a >= 21) {
                        int i37 = z17 ? i36 : i29;
                        if (!z17) {
                            i29 = i36;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = aVar.f317260f;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            i16 = i27;
                            point = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            i16 = i27;
                            point = new Point((((i37 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i29 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
                        }
                        if (aVar.a(point.x, point.y, format.f25715r)) {
                            break;
                        }
                        i28++;
                        f16 = f17;
                        i27 = i16;
                    } else {
                        i16 = i27;
                        int i38 = (((i29 + 16) - 1) / 16) * 16;
                        int i39 = (((i36 + 16) - 1) / 16) * 16;
                        if (i38 * i39 <= o8.l.e()) {
                            int i46 = z17 ? i39 : i38;
                            if (!z17) {
                                i38 = i39;
                            }
                            point = new Point(i46, i38);
                        } else {
                            i28++;
                            f16 = f17;
                            i27 = i16;
                        }
                    }
                }
                point = null;
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    iN = Math.max(iN, O(format.f25709i, iMax, iMax2));
                }
            }
            gVar = new g(iMax, iMax2, iN);
        }
        this.f287743q1 = gVar;
        int i47 = this.L1;
        MediaFormat mediaFormatN = format.n();
        mediaFormatN.setInteger("max-width", gVar.f287736a);
        mediaFormatN.setInteger("max-height", gVar.f287737b);
        int i48 = gVar.f287738c;
        if (i48 != -1) {
            mediaFormatN.setInteger("max-input-size", i48);
        }
        if (this.f287752y0) {
            mediaFormatN.setInteger("auto-frc", 0);
        }
        if (i47 != 0) {
            mediaFormatN.setFeatureEnabled("tunneled-playback", true);
            mediaFormatN.setInteger("audio-session-id", i47);
        }
        if (this.f287745s1 == null) {
            j9.a.d(S(aVar.f317258d));
            if (this.f287746t1 == null) {
                this.f287746t1 = DummySurface.b(this.X, aVar.f317258d);
            }
            this.f287745s1 = this.f287746t1;
        }
        mediaCodec.configure(mediaFormatN, this.f287745s1, mediaCrypto, 0);
        if (d0.f278579a < 23 || !this.K1) {
            return;
        }
        this.M1 = new h(this, mediaCodec, null);
    }
}
