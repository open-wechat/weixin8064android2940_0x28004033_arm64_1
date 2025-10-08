package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wxmm.v2conference;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.u40;

/* loaded from: classes13.dex */
public enum o2 {
    INSTANCE;

    public static final String Q1 = com.tencent.mm.sdk.platformtools.a3.f181961b;
    public static final short[] R1 = {128, 96, 240, 160, 320, 240, 480, 360, 640, 480, 1280, 720, 1920, 1080};
    public b A;
    public b B;
    public b B1;
    public b C;
    public b D;
    public b E;
    public b F;
    public e0 G;
    public e0 H;
    public e0 I;

    /* renamed from: J */
    public e0 f90561J;
    public e0 K;
    public e0 L;
    public e0 M;
    public e0 N;
    public final c3 P;
    public boolean Q;
    public boolean R;
    public boolean V;
    public b W;

    /* renamed from: f */
    public final a0 f90564f;

    /* renamed from: g */
    public final o f90565g;

    /* renamed from: h */
    public final v2 f90566h;

    /* renamed from: i */
    public final od4.k0 f90567i;

    /* renamed from: l1 */
    public final int[] f90568l1;

    /* renamed from: m */
    public final q3 f90569m;

    /* renamed from: n */
    public n2 f90570n;

    /* renamed from: o */
    public vw.g f90571o;

    /* renamed from: p */
    public String f90572p;

    /* renamed from: p0 */
    public final no1.g f90573p0;

    /* renamed from: p1 */
    public final int[] f90574p1;

    /* renamed from: q */
    public String f90575q;

    /* renamed from: r */
    public String f90577r;

    /* renamed from: t1 */
    public final q[] f90582t1;

    /* renamed from: u1 */
    public final q[] f90584u1;

    /* renamed from: v1 */
    public final a f90586v1;

    /* renamed from: w1 */
    public final boolean f90588w1;

    /* renamed from: x */
    public int f90589x;

    /* renamed from: x0 */
    public int f90590x0;

    /* renamed from: y0 */
    public int f90593y0;

    /* renamed from: s */
    public int f90579s = 0;

    /* renamed from: t */
    public int f90581t = 1;

    /* renamed from: u */
    public int f90583u = 480;

    /* renamed from: v */
    public int f90585v = 640;

    /* renamed from: w */
    public int f90587w = 133;

    /* renamed from: y */
    public int f90592y = 8;

    /* renamed from: z */
    public int f90595z = 15;
    public boolean S = false;
    public boolean T = false;
    public int U = -1;
    public long X = -1;
    public boolean Y = false;
    public boolean Z = false;

    /* renamed from: q1 */
    public int f90576q1 = 0;

    /* renamed from: r1 */
    public boolean f90578r1 = false;

    /* renamed from: s1 */
    public boolean f90580s1 = true;

    /* renamed from: x1 */
    public final q3 f90591x1 = new i1(this, Looper.getMainLooper());

    /* renamed from: y1 */
    public boolean f90594y1 = false;

    /* renamed from: z1 */
    public boolean f90596z1 = false;
    public boolean A1 = false;
    public final Runnable C1 = new h1(this);
    public final HashMap D1 = new HashMap();
    public final HashMap E1 = new HashMap();
    public final HashMap F1 = new HashMap();
    public e G1 = null;
    public final j H1 = new r1(this);
    public final HashMap I1 = new HashMap();
    public final j J1 = new s1(this);
    public final n K1 = new u1(this);
    public i L1 = null;
    public boolean M1 = false;
    public boolean N1 = false;
    public final vw.h O1 = new x1(this);

    /* renamed from: d */
    public final u2 f90562d = new u2();

    /* renamed from: e */
    public final f0 f90563e = new f0();

    o2() {
        this.f90589x = 0;
        this.f90573p0 = null;
        this.f90590x0 = 640;
        this.f90593y0 = 480;
        this.f90568l1 = null;
        this.f90574p1 = null;
        this.f90582t1 = null;
        this.f90584u1 = null;
        this.f90586v1 = null;
        a0 a0Var = new a0();
        this.f90564f = a0Var;
        this.f90565g = new o(a0Var);
        this.f90566h = new v2(a0Var);
        od4.k0 k0Var = new od4.k0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f90567i = k0Var;
        k0Var.f318811i = true;
        this.f90569m = new q3("openvoice_voip_worker");
        this.f90570n = n2.NotInRoom;
        this.f90572p = null;
        ot4.d.b(new t1(this), "updateDeviceInfo");
        this.Q = false;
        this.R = false;
        this.f90568l1 = new int[2];
        this.f90574p1 = new int[2];
        this.f90584u1 = new q[2];
        this.f90582t1 = new q[2];
        this.f90590x0 = 640;
        this.f90593y0 = 480;
        this.f90589x = 4259845;
        this.V = false;
        this.W = null;
        this.f90588w1 = true;
        this.f90586v1 = new a();
        if (!b41.e.f11854e.F()) {
            this.P = new c3();
        }
        this.f90573p0 = new no1.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2 r12, no1.b r13, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r14, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r15, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r16, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r17, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r18, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r19, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r20) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2.a(com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2, no1.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b):void");
    }

    public static void b(o2 o2Var, long j16, boolean z16, b bVar) {
        o2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: cgiJoinRoom imroomId: " + j16, null);
        o2Var.B1 = bVar;
        o2Var.h();
        i2 i2Var = new i2(o2Var, bVar);
        o2Var.K = i2Var;
        o2Var.f90563e.b(3, i2Var);
        k2 k2Var = new k2(o2Var, bVar);
        o2Var.L = k2Var;
        o2Var.f90563e.b(4, k2Var);
        t0 t0Var = new t0(o2Var, z16, bVar);
        o2Var.M = t0Var;
        o2Var.f90563e.b(22, t0Var);
        u0 u0Var = new u0(o2Var, bVar);
        o2Var.N = u0Var;
        o2Var.f90563e.b(23, u0Var);
        a0 a0Var = o2Var.f90564f;
        a0Var.f90418a.clear();
        a0Var.f90419b.clear();
        w0 w0Var = new w0(o2Var);
        o2Var.I = w0Var;
        o2Var.f90563e.b(20, w0Var);
        y0 y0Var = new y0(o2Var);
        o2Var.f90561J = y0Var;
        o2Var.f90563e.b(21, y0Var);
        o2Var.f90563e.b(29, new z0(o2Var));
        b1 b1Var = new b1(o2Var);
        o2Var.G = b1Var;
        o2Var.f90563e.b(24, b1Var);
        d1 d1Var = new d1(o2Var);
        o2Var.H = d1Var;
        o2Var.f90563e.b(26, d1Var);
        a0 a0Var2 = o2Var.f90564f;
        f1 f1Var = new f1(o2Var);
        synchronized (a0Var2.f90422e) {
            a0Var2.f90422e.add(f1Var);
        }
        a0 a0Var3 = o2Var.f90564f;
        a0Var3.getClass();
        a0Var3.f90423f = ((rd5.t0) rd5.t0.f344539d).d(new y(a0Var3), 1000L, 1000L);
        int i16 = o2Var.f90581t;
        int i17 = o2Var.f90589x;
        int i18 = o2Var.f90587w;
        int i19 = o2Var.f90592y;
        int i26 = o2Var.f90595z;
        String[] strArr = g0.f90468a;
        u40 u40Var = new u40();
        u40Var.f411298d = j16;
        u40Var.f411300f = i16;
        u40Var.f411303i = 4;
        u40Var.f411302h = true;
        u40Var.f411301g = z16;
        u40Var.f411307p = i19;
        u40Var.f411308q = i26;
        u40Var.f411309r = i18;
        u40Var.f411310s = i17;
        int iJoinRoom = -1;
        try {
            StringBuilder sb6 = new StringBuilder(1024);
            com.tencent.mm.plugin.voip.model.t1.f166754a.b(sb6);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "get ModelRoot: " + sb6.toString() + ", len: " + sb6.toString().length(), null);
            byte[] bytes = sb6.toString().getBytes();
            v2conference v2conferenceVar = g0.f90470c;
            v2conferenceVar.SetAppCmd(com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX, bytes, sb6.toString().length());
            iJoinRoom = v2conferenceVar.JoinRoom(u40Var.toByteArray(), u40Var.toByteArray().length);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "join room ret:" + iJoinRoom, null);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoice.OpenVoiceNativeEngine", e16, "JoinRoom exception", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "joinRoom ret:" + iJoinRoom, null);
        if (iJoinRoom == 0) {
            o2Var.f90594y1 = true;
            o2Var.u(bVar);
        } else {
            o2Var.h();
            o2Var.c(bVar, -10086, -4, "join room sdk failed: " + iJoinRoom);
        }
    }

    public final void c(b bVar, int i16, int i17, String str) {
        this.B1 = null;
        this.Q = false;
        if (i16 == 0 && i17 == 0) {
            this.f90570n = n2.InRoom;
        }
        synchronized (this.f90563e) {
            this.f90563e.c(3, this.K);
            this.f90563e.c(4, this.L);
            this.f90563e.c(22, this.M);
            this.f90563e.c(23, this.N);
            this.K = null;
            this.L = null;
            this.M = null;
            this.N = null;
        }
        ArrayList arrayList = this.f90564f.f90418a;
        if (bVar != null) {
            bVar.a(i16, i17, str, arrayList);
        }
        b bVar2 = this.D;
        if (bVar2 != null) {
            bVar2.a(0, 0, "", this.f90564f.a());
        }
    }

    public final void h() {
        this.f90594y1 = false;
        this.f90596z1 = false;
        this.A1 = false;
    }

    public final void i() {
        a0 a0Var = this.f90564f;
        a0Var.f90418a.clear();
        a0Var.f90419b.clear();
        a0 a0Var2 = this.f90564f;
        synchronized (a0Var2.f90422e) {
            a0Var2.f90422e.clear();
        }
        de5.c cVar = a0Var2.f90423f;
        if (cVar != null) {
            cVar.cancel(false);
        }
        o oVar = this.f90565g;
        p pVar = oVar.f90530a;
        if (pVar != null) {
            synchronized (pVar.f90597a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "stopPlay, isStart: %s %s", Boolean.valueOf(pVar.f90598b), Integer.valueOf(pVar.hashCode()));
                if (pVar.f90598b) {
                    mo1.a aVar = pVar.f90599c;
                    com.tencent.mm.plugin.voip.model.e eVar = aVar.f306053l;
                    if (eVar != null) {
                        eVar.e();
                        eVar.f();
                        aVar.f306053l = null;
                    }
                    pVar.f90600d.b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "stopPlaying cost: " + pVar.f90600d.a(), null);
                    pVar.f90598b = false;
                }
            }
        }
        oVar.f90540k = false;
        if (oVar.f90531b != null) {
            oVar.f90531b.l();
            oVar.f90531b = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioMgr", "finish pauseRecord", null);
        }
        oVar.f90533d = 3;
        mo1.a aVar2 = oVar.f90530a.f90599c;
        aVar2.u();
        aVar2.p("openvoice");
        aVar2.f306054m.a();
        bv4.m mVarC = bv4.n0.c(nf1.f.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((nf1.f) mVarC).f310833d.unRegisterBroadcasts();
        oVar.f90530a.f90599c.getClass();
        nf1.e eVar2 = nf1.f.f310832h;
        eVar2.m("openvoice");
        eVar2.d().f310833d.unRegisterBroadcasts();
        this.f90566h.d();
        synchronized (this.f90563e) {
            this.f90563e.c(24, this.G);
            this.f90563e.c(26, this.H);
            this.f90563e.c(20, this.I);
            this.f90563e.c(21, this.f90561J);
            this.G = null;
            this.H = null;
            this.I = null;
            this.f90561J = null;
        }
    }

    public void j(b bVar, vw.g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: user triggered exit conference", null);
        l(new g1(this, gVar, bVar));
    }

    public final int k(vw.g gVar) {
        SurfaceTexture surfaceTexture;
        this.S = false;
        this.U = -1;
        p2 p2Var = p2.INSTANCE;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceServiceIsolated", "setWaitingVoipChat mIsVoIPTalking:%b", Boolean.FALSE);
        synchronized (p2Var) {
            p2Var.f90605d = false;
        }
        r4.H("" + this.f90572p + "_wxa_voip").putBoolean("isCameraStart", false);
        t(-1, gVar.f387017d, "exitConference");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "appId:%s, exitConferenceSync set isCameraStart false and exit stop record if exist", this.f90572p);
        if (!(this.f90567i != null ? !r1.f318807e : true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "exitConferenceSync, stop ring", null);
            od4.k0 k0Var = this.f90567i;
            if (k0Var != null) {
                k0Var.f();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: trigger exit with reason: %s", gVar);
        if (this.M1) {
            c3 c3Var = this.P;
            if (c3Var != null) {
                c3Var.f90449a = null;
                c3Var.b();
            }
            this.M1 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "unregisterInterruptCallback", null);
        }
        this.f90571o = gVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "exitConferenceSync: release avcCodec: null", null);
        for (int i16 = 0; i16 < 2; i16++) {
            StringBuilder sb6 = new StringBuilder("mScreenEncStatusList[");
            sb6.append(i16);
            sb6.append("] = ");
            int[] iArr = this.f90568l1;
            sb6.append(iArr[i16]);
            sb6.append(", mHWScreenEncoderList[");
            sb6.append(i16);
            sb6.append("] = ");
            q[] qVarArr = this.f90582t1;
            sb6.append(qVarArr[i16]);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", sb6.toString(), null);
            iArr[i16] = 0;
            qVarArr[i16] = null;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            StringBuilder sb7 = new StringBuilder("mVideoEncStatusList[");
            sb7.append(i17);
            sb7.append("] = ");
            int[] iArr2 = this.f90574p1;
            sb7.append(iArr2[i17]);
            sb7.append(", mHWVideoEncoderList[");
            sb7.append(i17);
            sb7.append("] = ");
            q[] qVarArr2 = this.f90584u1;
            sb7.append(qVarArr2[i17]);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", sb7.toString(), null);
            iArr2[i17] = 0;
            qVarArr2[i17] = null;
        }
        this.f90576q1 = 0;
        if (this.Q) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: current joining room. waiting for exiting after joining", null);
            this.V = true;
            return -9999;
        }
        if (this.f90570n == n2.NotInRoom) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room! maybe is joining room", null);
            return 0;
        }
        int iOrdinal = gVar.ordinal();
        int iExitRoom = g0.f90470c.ExitRoom(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 5 ? 0 : 7 : 6 : 8 : 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "exitRoom ret:" + iExitRoom, null);
        this.f90569m.postDelayed(this.C1, 180000L);
        no1.g gVar2 = this.f90573p0;
        gVar2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.OpenVoiceRenderLogic", "close", null);
        oh5.l lVar = gVar2.f312999c;
        if (lVar != null && (surfaceTexture = (SurfaceTexture) lVar.f319908e) != null) {
            surfaceTexture.release();
        }
        gVar2.f312999c = null;
        if (gVar2.f312998b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.OpenVoiceEngineOp", "stopDecodeVideo", null);
            INSTANCE.s(null);
        }
        if (gVar2.f312998b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.OpenVoiceEngineOp", "stopDecodeScreen", null);
        }
        gVar2.f312998b = null;
        ro1.h hVar = gVar2.f312997a;
        if (hVar != null) {
            hVar.close();
        }
        gVar2.f312997a = null;
        if (this.N1) {
            this.N1 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "set isInterrupted false, onInterruptionEnd", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: exitConferenceSync released end", null);
        return iExitRoom;
    }

    public void l(Runnable runnable) {
        q3 q3Var = this.f90569m;
        if (q3Var.getSerialTag().equals(ee5.b.e())) {
            runnable.run();
        } else {
            q3Var.postAtFrontOfQueue(runnable);
        }
    }

    public void m(Runnable runnable) {
        q3 q3Var = this.f90569m;
        if (q3Var.getSerialTag().equals(ee5.b.e())) {
            runnable.run();
        } else {
            q3Var.post(runnable);
        }
    }

    public void n() {
        this.A = null;
        this.B = null;
        this.D = null;
        this.C = null;
        this.E = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: releaseCallback", null);
    }

    public final int o(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: reset sync, sdkReset %b", Boolean.valueOf(z16));
        this.f90562d.c(this.f90572p);
        o0.f90550a = 0;
        o0.f90551b = 0;
        o0.f90552c = 0;
        o0.f90553d = 0;
        o0.f90554e = 0;
        o0.f90555f = 0;
        o0.f90556g = 0;
        o0.f90557h = 0;
        o0.f90558i = 0;
        o0.f90559j = 0;
        this.f90572p = null;
        this.f90575q = null;
        i();
        this.R = false;
        l0 l0Var = l0.INSTANCE;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNetworkMgr", "hy: stop listen to network change", null);
        l0Var.a(1);
        if (z16) {
            int iUnInit = g0.f90470c.UnInit();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "unInit ret:" + iUnInit, null);
            return iUnInit;
        }
        this.f90563e.a(false);
        this.f90591x1.sendEmptyMessage(272);
        this.f90576q1 = 0;
        this.f90578r1 = false;
        this.f90580s1 = true;
        return 0;
    }

    public void p(boolean z16, b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: set handsFree: %b", Boolean.valueOf(z16));
        m(new m1(this, bVar, z16));
    }

    public void q(boolean z16, b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: set mute play: %b", Boolean.valueOf(z16));
        m(new k1(this, bVar, z16));
    }

    public void r(boolean z16, b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: set mute record: %b", Boolean.valueOf(z16));
        m(new l1(this, bVar, z16));
    }

    public void s(j jVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "setVideoFrameCallback: " + jVar, null);
        f0 f0Var = this.f90563e;
        if (f0Var != null) {
            f0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeCallbackMgr", "setFrameCallback: " + jVar, null);
            f0Var.f90461c = jVar;
        }
    }

    public final void t(Integer num, int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "stop record with error memberId:%s errorCode:%s reason:%s", num, Integer.valueOf(i16), str);
        int iIntValue = num.intValue();
        vw.f fVar = vw.f.RecordError;
        HashMap map = this.I1;
        a0 a0Var = this.f90564f;
        no1.g gVar = this.f90573p0;
        if (iIntValue != -1) {
            gVar.d(num.intValue(), "screenRecordCallback");
            c0 c0Var = (c0) map.get(num);
            if (c0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "force stop record failed: recorder for memberId %s not started yet", num);
                return;
            }
            c0Var.c();
            map.remove(num);
            String strB = a0Var.b(num.intValue());
            HashMap map2 = new HashMap();
            map2.put("openId", strB);
            m(new n1(this, fVar, i16, "force to stop record with reason " + str, map2));
            return;
        }
        for (Iterator it = map.entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry entry = (Map.Entry) it.next();
            Integer num2 = (Integer) entry.getKey();
            gVar.d(num2.intValue(), "screenRecordCallback");
            ((c0) entry.getValue()).c();
            map.remove(num2);
            String strB2 = a0Var.b(num2.intValue());
            HashMap map3 = new HashMap();
            map3.put("openId", strB2);
            m(new n1(this, fVar, i16, "force to stop record with reason " + str, map3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b r18) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2.u(com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b):void");
    }
}
