package om0;

import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class r0 extends n implements l {
    public final long A;
    public im0.g B;
    public jm0.b C;
    public jm0.w D;
    public gm0.d0 E;
    public k F;
    public final km0.a G;
    public final b1 H;
    public km0.a I;

    /* renamed from: J, reason: collision with root package name */
    public km0.a f320765J;
    public HandlerThread K;
    public HandlerThread L;
    public boolean M;
    public boolean N;
    public di5.l O;
    public Bitmap P;
    public w0 Q;
    public di5.l R;
    public long S;
    public final um0.a T;
    public volatile boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public int Y;
    public int Z;

    /* renamed from: a, reason: collision with root package name */
    public final String f320766a;

    /* renamed from: a0, reason: collision with root package name */
    public long f320767a0;

    /* renamed from: b, reason: collision with root package name */
    public final String f320768b;

    /* renamed from: b0, reason: collision with root package name */
    public int f320769b0;

    /* renamed from: c, reason: collision with root package name */
    public final int f320770c;

    /* renamed from: c0, reason: collision with root package name */
    public final int f320771c0;

    /* renamed from: d, reason: collision with root package name */
    public final String f320772d;

    /* renamed from: d0, reason: collision with root package name */
    public final int f320773d0;

    /* renamed from: e, reason: collision with root package name */
    public int f320774e;

    /* renamed from: e0, reason: collision with root package name */
    public volatile boolean f320775e0;

    /* renamed from: f, reason: collision with root package name */
    public int f320776f;

    /* renamed from: f0, reason: collision with root package name */
    public volatile boolean f320777f0;

    /* renamed from: g, reason: collision with root package name */
    public final int f320778g;

    /* renamed from: g0, reason: collision with root package name */
    public volatile boolean f320779g0;

    /* renamed from: h, reason: collision with root package name */
    public final int f320780h;

    /* renamed from: h0, reason: collision with root package name */
    public volatile boolean f320781h0;

    /* renamed from: i, reason: collision with root package name */
    public final int f320782i;

    /* renamed from: i0, reason: collision with root package name */
    public final q0 f320783i0;

    /* renamed from: j, reason: collision with root package name */
    public int f320784j;

    /* renamed from: j0, reason: collision with root package name */
    public final Runnable f320785j0;

    /* renamed from: k, reason: collision with root package name */
    public final int f320786k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f320787l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f320788m;

    /* renamed from: n, reason: collision with root package name */
    public final int f320789n;

    /* renamed from: o, reason: collision with root package name */
    public final int f320790o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f320791p;

    /* renamed from: q, reason: collision with root package name */
    public final int f320792q;

    /* renamed from: r, reason: collision with root package name */
    public final di5.l f320793r;

    /* renamed from: s, reason: collision with root package name */
    public final di5.l f320794s;

    /* renamed from: t, reason: collision with root package name */
    public final String f320795t;

    /* renamed from: u, reason: collision with root package name */
    public final int f320796u;

    /* renamed from: v, reason: collision with root package name */
    public final int f320797v;

    /* renamed from: w, reason: collision with root package name */
    public final int f320798w;

    /* renamed from: x, reason: collision with root package name */
    public final int f320799x;

    /* renamed from: y, reason: collision with root package name */
    public final int f320800y;

    /* renamed from: z, reason: collision with root package name */
    public long f320801z;

    /* JADX WARN: Removed duplicated region for block: B:106:0x0396  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r0(java.lang.String r22, java.lang.String r23, int r24, java.lang.String r25, android.graphics.Rect r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33, int r34, int r35, long r36, long r38, boolean r40, boolean r41, int r42, int r43, boolean r44, int r45, di5.l r46, di5.l r47, int r48, kotlin.jvm.internal.i r49) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om0.r0.<init>(java.lang.String, java.lang.String, int, java.lang.String, android.graphics.Rect, int, int, int, int, int, int, int, int, int, long, long, boolean, boolean, int, int, boolean, int, di5.l, di5.l, int, kotlin.jvm.internal.i):void");
    }

    public static final void e(r0 r0Var) {
        int i16;
        m2.j(r0Var.f320795t, "checkFinishEncode, encodeFrameCount:" + r0Var.Y + ", drawFrameCount:" + r0Var.Z + ", useRequestDraw:" + r0Var.f320779g0 + ", isFinishEncode:" + r0Var.f320781h0 + ", isDecodeEnd:" + r0Var.f320775e0, null);
        int i17 = r0Var.Y;
        if (i17 > 0 && (i16 = r0Var.Z) > 0 && i17 >= i16 && r0Var.f320775e0) {
            r0Var.f();
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEndWithFrameNumberMatch", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 90L, 1L);
        } else if (r0Var.f320775e0) {
            ((rd5.t0) rd5.t0.f344539d).A("DECODE_END_FINISH_ENCODE_CHECK");
            ((rd5.t0) rd5.t0.f344539d).k(r0Var.f320785j0, 1000L, "DECODE_END_FINISH_ENCODE_CHECK");
        }
    }

    @Override // om0.l
    public void a(di5.l blendBitmapProvider) {
        kotlin.jvm.internal.o.g(blendBitmapProvider, "blendBitmapProvider");
        this.O = blendBitmapProvider;
        k kVar = this.F;
        if (kVar != null) {
            kVar.f(blendBitmapProvider);
        }
    }

    @Override // om0.n, om0.l
    public int b() {
        int i16;
        m2.j(this.f320795t, "start remux, initFinish:" + this.M, null);
        boolean z16 = x8.f182599a;
        this.S = SystemClock.elapsedRealtime();
        Bitmap bitmap = this.P;
        if (bitmap != null && (i16 = this.f320798w) > 0) {
            this.P = com.tencent.mm.sdk.platformtools.x.s0(bitmap, -i16);
        }
        this.T.f374252b.b();
        if (this.M) {
            HandlerThread handlerThread = this.K;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.K = ah0.v.m("MediaCodecRemux_audioMix", false, new y(this));
            HandlerThread handlerThread2 = this.L;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            if (this.B != null) {
                this.L = ah0.v.m("MediaCodecRemux_videoMix", false, new z(this));
            }
        } else {
            this.N = true;
        }
        return 0;
    }

    @Override // om0.l
    public void c(di5.l blurBgProvider) {
        kotlin.jvm.internal.o.g(blurBgProvider, "blurBgProvider");
        this.R = blurBgProvider;
        k kVar = this.F;
        if (kVar != null) {
            kVar.g(blurBgProvider);
        }
    }

    @Override // om0.n
    public void d(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.P = bitmap;
        k kVar = this.F;
        if (kVar != null) {
            m2.j(kVar.f320727b, "setDrawBlendBitmap:" + bitmap.hashCode(), null);
            kVar.f320738m = bitmap;
        }
    }

    public final void f() {
        m2.j(this.f320795t, "finishEncode", null);
        if (this.f320787l) {
            jm0.w wVar = this.D;
            if (wVar != null) {
                wVar.d();
            }
            g(true);
        } else {
            jm0.b bVar = this.C;
            if (bVar != null) {
                bVar.b();
            }
        }
        ((rd5.t0) rd5.t0.f344539d).A("DECODE_END_FINISH_ENCODE_CHECK");
        this.f320781h0 = true;
    }

    public final synchronized void g(boolean z16) {
        di5.l lVar;
        m2.j(this.f320795t, "finishRemux, isVideo: " + z16 + ", isAudioRemuxFinish:" + this.W + ", isVideoRemuxFinish:" + this.V + ", isInvokeEndCallback:" + this.U, null);
        if (z16) {
            this.V = true;
        } else {
            this.W = true;
        }
        if (this.W && this.V && !this.U) {
            k kVar = this.F;
            if (kVar != null) {
                kVar.e();
            }
            this.T.a();
            this.U = true;
            try {
                w6.h(d1.f320695a.a(this.f320768b));
            } catch (Exception unused) {
            }
            this.f320783i0.b();
            this.G.d();
            km0.a aVar = this.f320765J;
            if (aVar != null) {
                aVar.d();
            }
            w0 w0Var = this.Q;
            if (w0Var != null && (lVar = w0Var.f320833n) != null) {
                ((u0) lVar).invoke(this.f320794s);
            }
            HandlerThread handlerThread = this.K;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            HandlerThread handlerThread2 = this.L;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            long j16 = this.S;
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            m2.j(this.f320795t, "remux used " + jElapsedRealtime + " decodeFrame:" + this.X + ", encodeFrame:" + this.Y + ", drawFrameCount:" + this.Z + ", writeDtsCount:" + this.f320769b0, null);
            try {
                if (com.tencent.mm.plugin.sight.base.e.c(this.f320772d, true) != null) {
                    um0.p pVar = um0.p.f374274a;
                    pVar.d(this.f320770c, jElapsedRealtime);
                    pVar.e(r0.f152631b, r0.f152634e, this.f320800y);
                    if (this.X / this.Y >= 1.5d) {
                        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxFrameCountDiffError", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 53L, 1L);
                    }
                    pVar.b(this.f320772d);
                }
            } catch (Exception unused2) {
            }
        }
    }

    public final hm0.d h() {
        int iMin = this.f320800y;
        int i16 = this.f320786k;
        if (i16 > 0) {
            iMin = Math.min(i16, iMin);
        }
        hm0.d dVar = new hm0.d(this.f320788m);
        dVar.f263311d = this.f320778g;
        dVar.f263312e = iMin;
        dVar.f263310c = this.f320776f;
        dVar.f263309b = this.f320774e;
        int i17 = this.f320789n;
        dVar.f263318k = i17;
        int i18 = this.f320790o;
        dVar.f263319l = i18;
        int i19 = this.f320792q;
        if (i19 > 0) {
            dVar.f263314g = i19;
        }
        while (true) {
            int i26 = dVar.f263312e;
            int i27 = (dVar.f263314g * i26) - 1;
            String str = this.f320795t;
            if (i27 > 1) {
                m2.j(str, "steve: hardcoder qp:" + i17 + ", " + i18, null);
                return dVar;
            }
            dVar.f263312e = i26 + 1;
            m2.e(str, "encodeConfig.frameRate + 1", null);
        }
    }

    public final synchronized void i(boolean z16, boolean z17) {
        m2.j(this.f320795t, "onDecoderEncoderFailed, isDecoder:" + z16 + " isEncoder:" + z17, null);
        this.f320783i0.b();
        if (z16) {
            im0.g gVar = this.B;
            if (gVar != null) {
                gVar.c();
            }
            this.B = null;
        }
        if (z17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 162L, 1L, false);
            jm0.b bVar = this.C;
            if (bVar != null) {
                bVar.e();
            }
            this.C = null;
        }
        if (!this.U) {
            this.H.b();
            k kVar = this.F;
            if (kVar != null) {
                kVar.e();
            }
            this.T.a();
            this.U = true;
            try {
                w6.h(d1.f320695a.a(this.f320768b));
                this.G.d();
                km0.a aVar = this.f320765J;
                if (aVar != null) {
                    aVar.d();
                }
                HandlerThread handlerThread = this.K;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                HandlerThread handlerThread2 = this.L;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                }
                w6.h(this.f320772d);
                long j16 = this.S;
                boolean z18 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                m2.j(this.f320795t, "onDecoderEncoderFailed, finish, costTime:" + jElapsedRealtime, null);
            } catch (Exception e16) {
                m2.n(this.f320795t, e16, "onDecoderEncoderFailed error:" + e16.getMessage(), new Object[0]);
            }
            di5.l lVar = this.f320794s;
            if (lVar != null) {
                lVar.invoke(null);
            }
        }
    }

    public final int j(int i16, int i17) {
        if (i16 <= i17) {
            return i17;
        }
        Integer numValueOf = Integer.valueOf((i17 - 1) & i16);
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return i16;
        }
        int iIntValue = numValueOf.intValue();
        return iIntValue * 2 > i17 ? (i16 - iIntValue) + i17 : i16 - iIntValue;
    }
}
