package d8;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes15.dex */
public class b0 extends o8.c implements j9.j {
    public final m X;
    public final w Y;
    public boolean Z;

    /* renamed from: l1, reason: collision with root package name */
    public int f208696l1;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f208697p0;

    /* renamed from: p1, reason: collision with root package name */
    public long f208698p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f208699q1;

    /* renamed from: x0, reason: collision with root package name */
    public MediaFormat f208700x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f208701y0;

    public b0(o8.e eVar, f8.b bVar, boolean z16, Handler handler, n nVar, d dVar, f... fVarArr) {
        super(1, eVar, bVar, z16);
        this.Y = new w(dVar, fVarArr, new a0(this, null));
        this.X = new m(handler, nVar);
    }

    @Override // o8.c
    public void A(String str, long j16, long j17) {
        m mVar = this.X;
        if (mVar.f208768b != null) {
            mVar.f208767a.post(new h(mVar, str, j16, j17));
        }
    }

    @Override // o8.c
    public void B(Format format) throws c8.e, IOException {
        super.B(format);
        m mVar = this.X;
        if (mVar.f208768b != null) {
            mVar.f208767a.post(new i(mVar, format));
        }
        this.f208701y0 = MimeTypes.AUDIO_RAW.equals(format.f25709i) ? format.f25723z : 2;
        this.f208696l1 = format.f25721x;
    }

    @Override // o8.c
    public void D(MediaCodec mediaCodec, MediaFormat mediaFormat) throws IllegalStateException, c8.e {
        int[] iArr;
        int i16;
        MediaFormat mediaFormat2 = this.f208700x0;
        boolean z16 = mediaFormat2 != null;
        String string = z16 ? mediaFormat2.getString("mime") : MimeTypes.AUDIO_RAW;
        if (z16) {
            mediaFormat = this.f208700x0;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.f208697p0 && integer == 6 && (i16 = this.f208696l1) < 6) {
            iArr = new int[i16];
            for (int i17 = 0; i17 < this.f208696l1; i17++) {
                iArr[i17] = i17;
            }
        } else {
            iArr = null;
        }
        try {
            this.Y.a(string, integer, integer2, this.f208701y0, 0, iArr);
        } catch (r e16) {
            throw c8.e.a(e16, this.f20480f);
        }
    }

    @Override // o8.c
    public boolean G(long j16, long j17, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i16, int i17, long j18, boolean z16) throws c8.e {
        if (this.Z && (i17 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i16, false);
            return true;
        }
        w wVar = this.Y;
        if (z16) {
            mediaCodec.releaseOutputBuffer(i16, false);
            this.V.f219613e++;
            if (wVar.M == 1) {
                wVar.M = 2;
            }
            return true;
        }
        try {
            if (!wVar.e(byteBuffer, j18)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i16, false);
            this.V.f219612d++;
            return true;
        } catch (s | v e16) {
            throw c8.e.a(e16, this.f20480f);
        }
    }

    @Override // o8.c
    public void I() throws IllegalStateException, c8.e {
        try {
            w wVar = this.Y;
            if (!wVar.Y && wVar.g() && wVar.b()) {
                p pVar = wVar.f208799h;
                long jD = wVar.d();
                pVar.f208778h = pVar.a();
                pVar.f208777g = SystemClock.elapsedRealtime() * 1000;
                pVar.f208779i = jD;
                pVar.f208771a.stop();
                wVar.f208815x = 0;
                wVar.Y = true;
            }
        } catch (v e16) {
            throw c8.e.a(e16, this.f20480f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    @Override // o8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int K(o8.e r10, com.google.android.exoplayer2.Format r11) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.b0.K(o8.e, com.google.android.exoplayer2.Format):int");
    }

    @Override // j9.j
    public c8.y a(c8.y yVar) {
        return this.Y.l(yVar);
    }

    @Override // c8.a, c8.g
    public void b(int i16, Object obj) throws IllegalStateException {
        w wVar = this.Y;
        if (i16 == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            if (wVar.Q != fFloatValue) {
                wVar.Q = fFloatValue;
                wVar.m();
                return;
            }
            return;
        }
        if (i16 != 3) {
            return;
        }
        c cVar = (c) obj;
        if (wVar.f208806o.equals(cVar)) {
            return;
        }
        wVar.f208806o = cVar;
        if (wVar.f208791b0) {
            return;
        }
        wVar.j();
        wVar.f208789a0 = 0;
    }

    @Override // j9.j
    public c8.y d() {
        return this.Y.f208811t;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01ba  */
    @Override // j9.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long e() {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.b0.e():long");
    }

    @Override // o8.c, c8.b0
    public boolean h() {
        if (!this.T) {
            return false;
        }
        w wVar = this.Y;
        return !wVar.g() || (wVar.Y && !wVar.f());
    }

    @Override // o8.c, c8.b0
    public boolean isReady() {
        return this.Y.f() || super.isReady();
    }

    @Override // c8.a, c8.b0
    public j9.j j() {
        return this;
    }

    @Override // c8.a
    public void m() {
        try {
            w wVar = this.Y;
            wVar.j();
            for (f fVar : wVar.f208794d) {
                fVar.reset();
            }
            wVar.f208789a0 = 0;
            wVar.Z = false;
            try {
                this.f317272u = null;
                H();
                synchronized (this.V) {
                }
                this.X.a(this.V);
            } catch (Throwable th6) {
                synchronized (this.V) {
                    this.X.a(this.V);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            try {
                this.f317272u = null;
                H();
                synchronized (this.V) {
                    this.X.a(this.V);
                    throw th7;
                }
            } catch (Throwable th8) {
                synchronized (this.V) {
                    this.X.a(this.V);
                    throw th8;
                }
            }
        }
    }

    @Override // c8.a
    public void o(boolean z16) throws IllegalStateException {
        e8.f fVar = new e8.f();
        this.V = fVar;
        m mVar = this.X;
        if (mVar.f208768b != null) {
            mVar.f208767a.post(new g(mVar, fVar));
        }
        int i16 = this.f20479e.f20497a;
        w wVar = this.Y;
        if (i16 == 0) {
            if (wVar.f208791b0) {
                wVar.f208791b0 = false;
                wVar.f208789a0 = 0;
                wVar.j();
                return;
            }
            return;
        }
        wVar.getClass();
        j9.a.d(j9.d0.f278579a >= 21);
        if (wVar.f208791b0 && wVar.f208789a0 == i16) {
            return;
        }
        wVar.f208791b0 = true;
        wVar.f208789a0 = i16;
        wVar.j();
    }

    @Override // o8.c, c8.a
    public void p(long j16, boolean z16) throws c8.e, IllegalStateException, IOException {
        super.p(j16, z16);
        this.Y.j();
        this.f208698p1 = j16;
        this.f208699q1 = true;
    }

    @Override // c8.a
    public void r() throws IllegalStateException {
        w wVar = this.Y;
        wVar.Z = true;
        if (wVar.g()) {
            wVar.O = System.nanoTime() / 1000;
            wVar.f208801j.play();
        }
    }

    @Override // c8.a
    public void t() throws IllegalStateException {
        w wVar = this.Y;
        wVar.Z = false;
        if (wVar.g()) {
            wVar.A = 0L;
            wVar.f208817z = 0;
            wVar.f208816y = 0;
            wVar.B = 0L;
            wVar.C = false;
            wVar.D = 0L;
            p pVar = wVar.f208799h;
            if (pVar.f208777g != -9223372036854775807L) {
                return;
            }
            pVar.f208771a.pause();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    @Override // o8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(o8.a r5, android.media.MediaCodec r6, com.google.android.exoplayer2.Format r7, android.media.MediaCrypto r8) {
        /*
            r4 = this;
            java.lang.String r5 = r5.f317255a
            int r0 = j9.d0.f278579a
            r1 = 24
            r2 = 0
            if (r0 >= r1) goto L37
            java.lang.String r0 = "OMX.SEC.aac.dec"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L37
            java.lang.String r5 = "samsung"
            java.lang.String r0 = j9.d0.f278581c
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L37
            java.lang.String r5 = j9.d0.f278580b
            java.lang.String r0 = "zeroflte"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L35
            java.lang.String r0 = "herolte"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L35
            java.lang.String r0 = "heroqlte"
            boolean r5 = r5.startsWith(r0)
            if (r5 == 0) goto L37
        L35:
            r5 = 1
            goto L38
        L37:
            r5 = r2
        L38:
            r4.f208697p0 = r5
            boolean r5 = r4.Z
            r0 = 0
            if (r5 == 0) goto L59
            android.media.MediaFormat r5 = r7.n()
            r4.f208700x0 = r5
            java.lang.String r1 = "audio/raw"
            java.lang.String r3 = "mime"
            r5.setString(r3, r1)
            android.media.MediaFormat r5 = r4.f208700x0
            r6.configure(r5, r0, r8, r2)
            android.media.MediaFormat r5 = r4.f208700x0
            java.lang.String r6 = r7.f25709i
            r5.setString(r3, r6)
            goto L62
        L59:
            android.media.MediaFormat r5 = r7.n()
            r6.configure(r5, r0, r8, r2)
            r4.f208700x0 = r0
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.b0.x(o8.a, android.media.MediaCodec, com.google.android.exoplayer2.Format, android.media.MediaCrypto):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // o8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o8.a y(o8.e r5, com.google.android.exoplayer2.Format r6, boolean r7) {
        /*
            r4 = this;
            java.lang.String r0 = r6.f25709i
            d8.w r1 = r4.Y
            d8.d r1 = r1.f208788a
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            int r0 = d8.w.c(r0)
            int[] r1 = r1.f208713a
            int r0 = java.util.Arrays.binarySearch(r1, r0)
            if (r0 < 0) goto L18
            r0 = r2
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L1d
            r0 = r2
            goto L1e
        L1d:
            r0 = r3
        L1e:
            if (r0 == 0) goto L2d
            r0 = r5
            o8.d r0 = (o8.d) r0
            r0.getClass()
            o8.a r0 = o8.l.f317283a
            if (r0 == 0) goto L2d
            r4.Z = r2
            return r0
        L2d:
            r4.Z = r3
            o8.a r5 = super.y(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.b0.y(o8.e, com.google.android.exoplayer2.Format, boolean):o8.a");
    }
}
