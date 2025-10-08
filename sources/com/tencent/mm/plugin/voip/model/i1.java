package com.tencent.mm.plugin.voip.model;

import android.media.AudioRecord;
import com.tencent.mm.sdk.platformtools.q3;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class i1 {
    public k1 S;
    public ByteBuffer W;

    /* renamed from: d, reason: collision with root package name */
    public final g1 f166547d;

    /* renamed from: u, reason: collision with root package name */
    public q3 f166564u;

    /* renamed from: a, reason: collision with root package name */
    public volatile e f166544a = null;

    /* renamed from: b, reason: collision with root package name */
    public volatile wk.w f166545b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f166546c = 1;

    /* renamed from: e, reason: collision with root package name */
    public long f166548e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f166549f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f166550g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final Object f166551h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public int f166552i = 0;

    /* renamed from: j, reason: collision with root package name */
    public boolean f166553j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f166554k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f166555l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f166556m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f166557n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f166558o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f166559p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f166560q = 1;

    /* renamed from: r, reason: collision with root package name */
    public int f166561r = 1;

    /* renamed from: s, reason: collision with root package name */
    public long f166562s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f166563t = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f166565v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f166566w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f166567x = 1;

    /* renamed from: y, reason: collision with root package name */
    public int f166568y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f166569z = 0;
    public int A = 0;
    public int B = 0;
    public int C = -1;
    public int D = -1;
    public int E = 48000;
    public int F = 256;
    public int G = 16000;
    public int H = 256;
    public int I = 16;

    /* renamed from: J, reason: collision with root package name */
    public int f166543J = 2;
    public int K = 0;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public int O = 0;
    public boolean P = nd4.b0.c();
    public final wk.v Q = new j1(this);
    public boolean R = false;
    public int T = 640;
    public int U = 480;
    public final int V = v55.c1.f378898a.i(v55.y.RepairerConfig_VOIP_ForceHardEncode_Int, 0);

    public i1(g1 g1Var) {
        this.f166547d = g1Var;
        q3 q3Var = this.f166564u;
        if (q3Var == null || q3Var.isQuit()) {
            this.f166564u = new q3("VoipDeviceHandler_stopDev");
        }
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord, recorder %s", this.f166545b);
        if (this.f166564u == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord failed but mDevHandler is null", null);
            return;
        }
        synchronized (this.f166551h) {
            if (this.f166544a != null || this.f166545b != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord process post runnable", null);
                q3 q3Var = this.f166564u;
                if (q3Var != null) {
                    q3Var.removeCallbacksAndMessages(null);
                    this.f166564u.post(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.i1$$a
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalStateException {
                            i1 i1Var = this.f166570d;
                            i1Var.getClass();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord process post success and wait running", null);
                            if (i1Var.f166544a != null) {
                                i1Var.f166544a.e();
                                i1Var.f166544a.f();
                                i1Var.f166544a = null;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord finish stopRecord and release player", null);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord do stopRecord", null);
                            if (i1Var.f166545b != null) {
                                i1Var.f166545b.l();
                                i1Var.f166545b = null;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord finish stopRecord and release recorder", null);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "forceCleanRecord process post success and quitSafely", null);
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b() {
        /*
            r6 = this;
            int r0 = r6.f166566w
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Lf
            int r0 = r6.B
            if (r0 != r2) goto Lf
            int r0 = r6.D
            if (r0 < 0) goto L28
            goto L29
        Lf:
            com.tencent.mm.plugin.voip.model.e r0 = r6.f166544a
            if (r0 == 0) goto L28
            com.tencent.mm.plugin.voip.model.g1 r0 = r6.f166547d
            com.tencent.mm.plugin.voip.model.v2protocal r0 = r0.f166478x
            com.tencent.mm.plugin.voip.model.l1 r0 = r0.Q1
            byte r0 = r0.f166673j
            if (r0 != r2) goto L28
            com.tencent.mm.plugin.voip.model.e r0 = r6.f166544a
            if (r0 == 0) goto L28
            com.tencent.mm.plugin.voip.model.e r0 = r6.f166544a
            int r0 = r0.g()
            goto L29
        L28:
            r0 = r1
        L29:
            java.lang.Class<nf1.f> r2 = nf1.f.class
            bv4.m r3 = bv4.n0.c(r2)
            java.lang.String r4 = "getService(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            nf1.f r3 = (nf1.f) r3
            mf1.h r3 = r3.f310834e
            if (r3 != 0) goto L59
            mf1.j r3 = new mf1.j
            r3.<init>()
            bv4.m r5 = bv4.n0.c(r2)
            kotlin.jvm.internal.o.f(r5, r4)
            nf1.f r5 = (nf1.f) r5
            r5.f310834e = r3
            bv4.m r2 = bv4.n0.c(r2)
            kotlin.jvm.internal.o.f(r2, r4)
            nf1.f r2 = (nf1.f) r2
            java.lang.String r4 = "music"
            java.lang.String[] r2 = r2.f310836g
            r2[r1] = r4
        L59:
            int r1 = r3.f(r0)
            float r1 = (float) r1
            int r0 = nf1.f.ga(r0)
            float r0 = (float) r0
            float r0 = r0 / r1
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r1
            int r0 = (int) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i1.b():int");
    }

    public int c() {
        if (this.f166544a == null || this.f166547d.f166478x.Q1.f166673j != 1) {
            return 0;
        }
        return this.f166544a.L;
    }

    public int d() {
        int i16;
        if (this.f166545b == null || this.f166547d.f166478x.Q1.f166673j != 1 || (i16 = this.f166545b.f392673a) == 6) {
            return 0;
        }
        return i16;
    }

    public final void e() {
        nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "seenli, player=" + this.f166544a);
        if (this.f166544a != null) {
            this.D = this.f166544a.h(false);
        } else {
            nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "player == null, return...");
            this.D = -1;
        }
        nf1.f.aa().e();
        this.O = nf1.f.aa().e();
        vn.c cVar = vn.v1.f384935c;
        if (!cVar.f384701a) {
            this.O = 3;
            if (eo.e0.g() && 2 == vn.v1.f384945m.f384862h) {
                this.O = 2;
            }
            int i16 = cVar.C;
            if (i16 > -1) {
                this.O = i16;
            }
        } else if (cVar.b()) {
            int i17 = cVar.f384705c;
            if (i17 >= 0) {
                this.O = i17;
            } else if (cVar.f384707d >= 0) {
                this.O = 2;
            }
        } else if (cVar.a() && cVar.d() >= 0) {
            this.O = cVar.d();
        }
        int i18 = this.O;
        if (i18 == 3) {
            if (this.D != 0) {
                this.D = -1;
            }
        } else if (i18 != 0) {
            this.D = -1;
        } else if (this.D != 3) {
            this.D = -1;
        }
    }

    public void f(int i16, int i17, int i18, int i19) {
        this.K = i16;
        this.L = i17;
        this.M = i18;
        this.N = i19;
        nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "seenli, setOpenslParamsXExpt setXOpenslNativePlayFs=" + this.K + ", setXOpenslPcmPlayFormat=" + this.L + ", setXOpenslPlayChannels=" + this.M + ", setXOpenslNativeRecFs=" + this.N);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x026e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0250 A[Catch: all -> 0x03da, TryCatch #4 {, blocks: (B:4:0x001d, B:6:0x0024, B:7:0x002d, B:9:0x0030, B:11:0x0070, B:12:0x0079, B:14:0x007c, B:18:0x009d, B:20:0x00a5, B:22:0x00c6, B:27:0x00ec, B:29:0x00f1, B:34:0x00fa, B:36:0x00ff, B:41:0x0109, B:46:0x0115, B:51:0x011e, B:56:0x0128, B:58:0x0136, B:61:0x013d, B:63:0x0142, B:65:0x01d0, B:66:0x01eb, B:68:0x01ee, B:70:0x0204, B:75:0x020e, B:79:0x0236, B:92:0x024c, B:94:0x0250, B:95:0x026b, B:97:0x026e, B:98:0x02a4, B:102:0x02d6, B:103:0x02de, B:101:0x02b4, B:105:0x02e0, B:106:0x02f1, B:62:0x0140, B:59:0x0139, B:55:0x0126, B:50:0x011c, B:45:0x0113, B:40:0x0107, B:35:0x00fd, B:28:0x00ef, B:21:0x00b0, B:17:0x0099), top: B:155:0x001d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 989
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i1.g():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0380  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i1.h():void");
    }

    public final void i() {
        a aVar = new a();
        nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "  VoipDeivceHandler.GetAudioDeviceFmt, record samplerate:" + aVar.f166264b + ", framelen: " + aVar.f166265c + ", ret:" + this.f166547d.f166478x.b(aVar));
        this.f166545b = new wk.w(aVar.f166264b, aVar.f166263a, 1);
        this.f166545b.g(aVar.f166265c);
        this.f166545b.F = String.valueOf(yc4.v.fa().n());
        this.f166545b.j(true);
        this.f166545b.f(true);
        this.f166545b.f392685m = -19;
        this.f166545b.h(1, false);
        this.f166545b.i(true);
        this.f166545b.f392697y = this.Q;
        if (!this.f166545b.k() && this.f166545b.f392673a != 13) {
            this.f166552i = 1;
        }
        v2protocal v2protocalVar = this.f166547d.f166478x;
        AudioRecord audioRecord = this.f166545b.f392696x;
        v2protocalVar.f166800f0 = audioRecord != null ? audioRecord.getAudioSource() : -1;
        this.f166547d.f166478x.f166791c0 = (int) this.f166545b.G;
        this.f166547d.f166478x.f166794d0 = nf1.f.fa();
        this.f166547d.f166478x.Z = aVar.f166264b;
        nd4.d0.a("MicroMsg.Voip.VoipDeviceHandler", "  VoipDeivceHandler.m_iAudioDevErr:" + this.f166552i);
        g1 g1Var = this.f166547d;
        int i16 = this.f166552i;
        g1Var.f166478x.M = Math.abs(i16);
        if (i16 != 0) {
            g1Var.f166480z.u();
        }
        this.f166547d.f166478x.Q1.f166673j = (byte) 1;
    }

    public synchronized void j() {
        AudioRecord audioRecord;
        l3 l3Var;
        int i16 = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "stopDev, recorder: %s", this.f166545b);
        if (this.f166546c == 3) {
            nd4.d0.b("MicroMsg.Voip.VoipDeviceHandler", "devcie stoped already.");
            if (eo.h.c(25) && this.B == 1) {
                this.f166547d.f166478x.releaseAudioDevice();
            }
            a();
            return;
        }
        nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "stop device..");
        this.f166546c = 3;
        if (this.S != null) {
            nd4.d0.a("MicroMsg.Voip.VoipDeviceHandler", "stop videodecode thread..");
            k1 k1Var = this.S;
            k1Var.getClass();
            try {
                g1 g1Var = k1Var.f166658q.f166547d;
                if (g1Var != null && (l3Var = g1Var.f166480z) != null) {
                    l3Var.O();
                }
                k1Var.f166651g = true;
                k1Var.f166649e.open();
            } catch (Exception unused) {
            }
            this.S.b();
            this.S = null;
        }
        this.P = nd4.b0.c();
        this.f166560q = 1;
        this.f166561r = 1;
        this.f166562s = 0L;
        this.f166563t = 0L;
        this.f166548e = 0L;
        this.f166549f = 0L;
        this.f166550g = 1;
        this.f166552i = 0;
        if (this.B == 1) {
            v2protocal v2protocalVar = this.f166547d.f166478x;
            v2protocalVar.S = v2protocalVar.OpenslPlayCallBackNum();
            v2protocal v2protocalVar2 = this.f166547d.f166478x;
            v2protocalVar2.R = v2protocalVar2.OpenslRecordCallBackNum();
            this.f166547d.f166478x.f166818l0 = b();
            this.f166547d.f166478x.f166797e0 = nf1.f.fa();
            v2protocal v2protocalVar3 = this.f166547d.f166478x;
            int i17 = this.C;
            if (i17 >= 0) {
                i = i17 != 1 ? i17 != 4 ? -1 : 7 : 1;
            }
            v2protocalVar3.f166803g0 = i;
            v2protocalVar3.f166812j0 = this.D;
            synchronized (this.f166551h) {
                this.f166547d.f166478x.releaseAudioDevice();
            }
            nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "opensl stopDev finished");
            a();
        } else {
            this.f166547d.f166478x.N = d();
            this.f166547d.f166478x.O = c();
            this.f166547d.f166478x.R = (this.f166545b == null || this.f166547d.f166478x.Q1.f166673j != 1) ? -2 : this.f166545b.b();
            v2protocal v2protocalVar4 = this.f166547d.f166478x;
            if (this.f166544a != null && this.f166547d.f166478x.Q1.f166673j == 1) {
                i16 = this.f166544a.M;
            }
            v2protocalVar4.S = i16;
            this.f166547d.f166478x.f166818l0 = b();
            this.f166547d.f166478x.f166797e0 = nf1.f.fa();
            this.f166547d.f166478x.f166803g0 = (this.f166545b == null || (audioRecord = this.f166545b.f392696x) == null) ? -1 : audioRecord.getAudioSource();
            this.f166547d.f166478x.f166812j0 = this.f166544a != null ? this.f166544a.g() : -1;
            a();
        }
    }
}
