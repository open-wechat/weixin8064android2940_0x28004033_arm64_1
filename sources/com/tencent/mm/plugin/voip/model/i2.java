package com.tencent.mm.plugin.voip.model;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.widget.RemoteViews;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.plugin.voip.widget.VoipNewForegroundService;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import dl.u00;
import gl.jb;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.oo6;
import wq4.op6;
import wq4.vj6;

/* loaded from: classes13.dex */
public class i2 {
    public static final rj.j F = new mn0.i(5);
    public final com.tencent.mm.network.s0 A;
    public final c63.e B;
    public final e4 C;
    public nd4.z D;
    public vd4.p1 E;

    /* renamed from: a */
    public e3 f166574a;

    /* renamed from: b */
    public yc4.a f166575b;

    /* renamed from: e */
    public boolean f166578e;

    /* renamed from: f */
    public boolean f166579f;

    /* renamed from: g */
    public boolean f166580g;

    /* renamed from: h */
    public String f166581h;

    /* renamed from: n */
    public volatile md4.a f166587n;

    /* renamed from: v */
    public long f166595v;

    /* renamed from: x */
    public final bd4.c1 f166597x;

    /* renamed from: y */
    public boolean f166598y;

    /* renamed from: z */
    public final c0 f166599z;

    /* renamed from: c */
    public volatile boolean f166576c = false;

    /* renamed from: d */
    public volatile boolean f166577d = false;

    /* renamed from: i */
    public long f166582i = 0;

    /* renamed from: j */
    public final Map f166583j = new HashMap();

    /* renamed from: k */
    public final int f166584k = -1;

    /* renamed from: l */
    public long f166585l = 0;

    /* renamed from: m */
    public long f166586m = 0;

    /* renamed from: o */
    public boolean f166588o = false;

    /* renamed from: p */
    public boolean f166589p = false;

    /* renamed from: q */
    public boolean f166590q = false;

    /* renamed from: r */
    public boolean f166591r = false;

    /* renamed from: s */
    public op6 f166592s = null;

    /* renamed from: t */
    public long f166593t = 0;

    /* renamed from: u */
    public boolean f166594u = false;

    /* renamed from: w */
    public long f166596w = 0;

    public i2() {
        this.f166578e = false;
        this.f166579f = false;
        this.f166580g = false;
        this.f166581h = null;
        this.f166595v = 0L;
        bd4.c1 c1Var = new bd4.c1();
        this.f166597x = c1Var;
        this.f166598y = true;
        j2 j2Var = new j2(this);
        this.A = j2Var;
        k2 k2Var = new k2(this);
        this.B = k2Var;
        this.C = new e4(Looper.getMainLooper(), (d4) new m2(this), true);
        new HashMap();
        e3 e3Var = new e3();
        this.f166574a = e3Var;
        this.f166595v = 0L;
        this.f166578e = false;
        this.f166579f = false;
        this.f166581h = null;
        this.f166580g = false;
        this.f166599z = new c0(c1Var, e3Var);
        rg0.j1.n().a(j2Var);
        ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).ma(2, k2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j(android.content.Context r7, boolean r8) {
        /*
            java.lang.Class<h70.j> r0 = h70.j.class
            bv4.m r0 = bv4.n0.c(r0)
            h70.j r0 = (h70.j) r0
            g70.f r0 = (g70.f) r0
            boolean r0 = r0.ya(r7)
            java.lang.String r1 = "android.permission.RECORD_AUDIO"
            int r1 = u3.j.a(r7, r1)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L24
            if (r8 == 0) goto L22
            java.lang.String r1 = "android.permission.CAMERA"
            int r7 = u3.j.a(r7, r1)
            if (r7 != 0) goto L24
        L22:
            r7 = r3
            goto L25
        L24:
            r7 = r2
        L25:
            java.lang.Class<yt4.n0> r1 = yt4.n0.class
            bv4.m r4 = bv4.n0.c(r1)
            yt4.n0 r4 = (yt4.n0) r4
            yt4.h0 r5 = yt4.h0.CAMERA
            yt4.g0 r6 = yt4.g0.f439599g
            yt4.e1 r4 = (yt4.e1) r4
            boolean r4 = r4.sa(r5, r6)
            if (r4 == 0) goto L4b
            bv4.m r1 = bv4.n0.c(r1)
            yt4.n0 r1 = (yt4.n0) r1
            yt4.h0 r4 = yt4.h0.MICRO_PHONE
            yt4.e1 r1 = (yt4.e1) r1
            boolean r1 = r1.sa(r4, r6)
            if (r1 == 0) goto L4b
            r1 = r3
            goto L4c
        L4b:
            r1 = r2
        L4c:
            if (r0 == 0) goto L52
            if (r7 == 0) goto L52
            if (r1 != 0) goto L68
        L52:
            r4 = 2
            if (r8 == 0) goto L57
            r8 = r4
            goto L58
        L57:
            r8 = r3
        L58:
            jd4.s r5 = jd4.s.f279527a
            jd4.r r5 = jd4.s.f279529c
            r5.f279524c = r8
            if (r7 != 0) goto L62
            r4 = 3
            goto L66
        L62:
            if (r0 != 0) goto L65
            goto L66
        L65:
            r4 = -1
        L66:
            r5.f279525d = r4
        L68:
            if (r0 == 0) goto L6f
            if (r7 == 0) goto L6f
            if (r1 == 0) goto L6f
            r2 = r3
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i2.j(android.content.Context, boolean):boolean");
    }

    public void A(int i16, int i17) {
        g1 g1Var = this.f166574a.f166394a;
        if (i16 == 1) {
            int i18 = g1Var.G;
            if (i18 == 0) {
                g1Var.G = 1;
            } else if (i18 == 2) {
                g1Var.G = 3;
            }
        } else if (i16 == 2) {
            int i19 = g1Var.G;
            if (i19 == 1) {
                g1Var.G = 0;
            } else if (i19 == 3) {
                g1Var.G = 2;
            }
        } else {
            g1Var.getClass();
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "zhengxue: audio device occupied stat sync stat " + i16 + " app " + i17);
        try {
            byte[] bArr = new byte[4];
            bArr[0] = (byte) i16;
            v2protocal v2protocalVar = g1Var.f166478x;
            v2protocalVar.setJNIAppCmd(2, bArr, 4);
            oo6 oo6Var = new oo6();
            oo6Var.f406709d = i16;
            oo6Var.f406710e = i17;
            vj6 vj6Var = new vj6();
            vj6Var.f412584d = 4;
            vj6Var.f412585e = new com.tencent.mm.protobuf.g(oo6Var.toByteArray());
            v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
        } catch (Exception unused) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "onAudioDevOccupiedStat Error");
        }
    }

    public void B(int i16, long j16, boolean z16, String str) {
        if (i16 == this.f166574a.f166417x && i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "current room id %s have been exit.", Integer.valueOf(i16));
            return;
        }
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).da(String.valueOf(j16), 1);
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).ma(String.valueOf(j16), 2, z16 ? 1 : 2, 1);
        n80.n nVar = (n80.n) bv4.n0.c(n80.n.class);
        String strValueOf = String.valueOf(j16);
        boolean z17 = false;
        if (!this.f166574a.h()) {
            this.f166574a.getClass();
            if (!((ho.b.q() || com.tencent.mm.sdk.platformtools.s1.a(com.tencent.mm.sdk.platformtools.a3.f181960a)) ? false : true)) {
                z17 = true;
            }
        }
        ((kb0.m) nVar).ga(strValueOf, z17, 1);
        if (!((s95.m) bv4.n0.c(s95.m.class)).a1()) {
            x3.h(new l2(this, i16, j16, z16, str));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Voip.VoipService", "onDelayInvite: now ilink voip talking, busy " + i16, null);
        this.f166574a.d(i16, j16, 2, null, null, this.f166581h);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(byte[] r24) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i2.C(byte[]):void");
    }

    public m1 D(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        int iHashCode = str.hashCode();
        rj.j jVar = F;
        m1 m1Var = (m1) ((on0.f) jVar).get(Integer.valueOf(iHashCode));
        if (m1Var != null) {
            return m1Var;
        }
        m1 m1Var2 = new m1();
        if (!m1Var2.a(str)) {
            return null;
        }
        ((on0.f) jVar).j(Integer.valueOf(iHashCode), m1Var2);
        return m1Var2;
    }

    public final void E(int i16) {
        VoipCallingStatusEvent voipCallingStatusEvent = new VoipCallingStatusEvent();
        e3 e3Var = this.f166574a;
        boolean z16 = e3Var.f166416w;
        u00 u00Var = voipCallingStatusEvent.f52283g;
        u00Var.f214194a = z16;
        u00Var.f214196c = e3Var.f166415v;
        u00Var.f214195b = e3Var.f166414u;
        u00Var.f214197d = i16;
        voipCallingStatusEvent.e();
    }

    public void F(String str, boolean z16, boolean z17, long j16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "bindVoipForegroundIfNeed", new Object[0]);
        if (z16) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (!z16) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (eo.h.c(26)) {
            Intent intent = new Intent();
            intent.putExtra("isRecalled", z17);
            intent.putExtra("Voip_User", str);
            intent.putExtra("Voip_CallRoomKey", j16);
            intent.putExtra("Voip_VideoCall", z16);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, VoipNewForegroundService.class);
            try {
                com.tencent.mm.sdk.platformtools.a3.f181960a.startService(intent);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipService", e16, "using start foreground service to bindVoipForegroundIfNeed error: %s", e16.getMessage());
            }
        }
    }

    public void G() {
        this.f166587n = null;
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(41);
    }

    public void H() {
        md4.a aVar = this.f166587n;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "do not need voip resume", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "resetFullscreenIntent ", null);
        e3 e3Var = this.f166574a;
        String str = e3Var.f166414u;
        boolean z16 = e3Var.f166416w;
        boolean z17 = e3Var.f166415v;
        long j16 = aVar.f304361d;
        G();
        M(com.tencent.mm.sdk.platformtools.a3.f181960a, str, j16, z16, z17, true);
    }

    public void I(boolean z16, boolean z17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "setCalling " + z16 + "  videoCall " + z17 + "username " + str, null);
        this.f166578e = z16;
        if (z17) {
            this.f166579f = z16;
            this.f166574a.f166394a.f166478x.K = 0;
        } else {
            this.f166574a.f166394a.f166478x.K = 1;
        }
        this.f166581h = str;
        this.f166574a.f166394a.f166478x.Q1.getClass();
    }

    public void J(int i16) {
        this.f166574a.f166394a.f166478x.L = Math.abs(i16);
    }

    public void K(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "setEngineHeadsetPlugged, %s", Boolean.valueOf(z16));
        byte[] bArr = {z16 ? (byte) 1 : (byte) 0};
        this.f166574a.f166394a.f166478x.setAppCmd(425, bArr, 1);
        if (!z16) {
            this.f166574a.f166394a.f166478x.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX, bArr, 1);
            this.f166574a.f166394a.f166478x.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX, bArr, 1);
            return;
        }
        if (nf1.f.sa()) {
            this.f166574a.f166394a.f166478x.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX, bArr, 1);
        }
        if (nf1.f.ma()) {
            this.f166574a.f166394a.f166478x.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX, bArr, 1);
        }
    }

    public void L(Context context, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "startVideoCall, toUser:" + str, null);
        if (x8.K0(str)) {
            return;
        }
        if (System.currentTimeMillis() - this.f166582i >= 2000 || System.currentTimeMillis() - this.f166582i <= 0) {
            if (System.currentTimeMillis() - this.f166585l < this.f166586m && System.currentTimeMillis() - this.f166585l > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "fail! cuz overloadInterval fail!", null);
                tw4.e1.m(context, R.string.kd9, R.string.kdo, null);
                return;
            }
            this.f166582i = System.currentTimeMillis();
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true) == null) {
                return;
            }
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).r2()) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                r1Var.g(context.getString(R.string.kcq));
                r1Var.n(context.getString(R.string.vi));
                r1Var.l(new i2$$b());
                r1Var.o();
                return;
            }
            g1 g1Var = this.f166574a.f166394a;
            if (2 != g1Var.f166456b) {
                g1Var.f166456b = 2;
            }
            ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).da(String.valueOf(n()), 1);
            M(context, str, n(), true, true, false);
            VoipEvent voipEvent = new VoipEvent();
            voipEvent.f52286g.f214525b = 7;
            voipEvent.e();
        }
    }

    public final void M(Context context, final String str, final long j16, final boolean z16, final boolean z17, final boolean z18) {
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        boolean z19 = false;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_mutex_adjust, false);
        if (zNa) {
            I(true, z17, str);
        }
        fd4.f fVar = fd4.f.f227957a;
        fd4.f.f227958b = 1;
        fVar.g(z16);
        nd4.b0.n();
        e3 e3Var = this.f166574a;
        e3Var.f166414u = str;
        e3Var.f166416w = z16;
        e3Var.f166415v = z17;
        G();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "start VideoActivity in foreground,%s bSetCallFlagBeforeUI %b", Boolean.valueOf(xVar.f51246n), Boolean.valueOf(zNa));
        final long jM = m();
        if (nd4.b0.f310386c && z17 && this.E == null) {
            yc4.v.aa().d();
            if (eo.h.a(26) || z16 || (xVar.f51246n && !u() && !v())) {
                z19 = true;
            }
            vd4.p1 p1Var = new vd4.p1(z16, z19);
            this.E = p1Var;
            if (nd4.b0.f310396m) {
                p1Var.f();
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new n2(this, z17, str, j16));
        final Context context3 = context2;
        ((or2.e) bv4.n0.c(or2.e.class)).b4(context3, str, z17, new di5.l() { // from class: com.tencent.mm.plugin.voip.model.i2$$c
            @Override // di5.l
            public final Object invoke(Object obj) throws Resources.NotFoundException {
                String str2;
                Context context4;
                Intent intent;
                boolean z26;
                long j17;
                String str3;
                RemoteViews remoteViews;
                Object obj2;
                Object obj3;
                boolean z27;
                Context context5;
                boolean z28;
                String string;
                RemoteViews remoteViews2;
                i2 i2Var = this.f166601d;
                long j18 = jM;
                String str4 = str;
                boolean z29 = z17;
                long j19 = j16;
                boolean z36 = z16;
                long j26 = jCurrentTimeMillis;
                boolean z37 = z18;
                Context context6 = context3;
                Intent intent2 = (Intent) obj;
                if (j18 == i2Var.f166574a.f166417x && j18 != 0) {
                    i2Var.G();
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "current room is exit %s", Long.valueOf(j18));
                    return null;
                }
                if (nd4.b0.f310392i) {
                    i2Var.f166576c = true;
                    str2 = "MicroMsg.Voip.VoipService";
                    context4 = context6;
                    intent = intent2;
                    i2Var.F(str4, z29, false, j19);
                } else {
                    str2 = "MicroMsg.Voip.VoipService";
                    context4 = context6;
                    intent = intent2;
                }
                nd4.m0 m0Var = new nd4.m0();
                i2Var.D = m0Var;
                m0Var.f310475w = z36;
                m0Var.f310476x = z29;
                j0.p(i2Var.z());
                intent.putExtra("Voip_User", str4);
                intent.putExtra("Voip_Outcall", z36);
                intent.putExtra("Voip_VideoCall", z29);
                intent.putExtra("Voip_LastPage_Hash", j26);
                intent.putExtra("Voip_CallRoomKey", j19);
                if (!z36 && eo.h.c(29) && (!com.tencent.mm.app.x.INSTANCE.f51246n || i2Var.u() || i2Var.v())) {
                    z26 = z37;
                    j17 = j26;
                    i2Var.f166587n = new md4.a(false, z29, str4, z37, j19);
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String strH1 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(intent.getStringExtra("Voip_User"), true).h1();
                    ((o53.a) u0Var).getClass();
                    String strC = nt0.x1.c(strH1);
                    if (ho.b.a()) {
                        remoteViews2 = new RemoteViews(com.tencent.mm.sdk.platformtools.a3.f181961b, R.layout.d4o);
                        remoteViews2.setTextViewText(R.id.kg0, strC);
                        if (intent.getBooleanExtra("Voip_VideoCall", true)) {
                            string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.kc3);
                            remoteViews2.setImageViewResource(R.id.kfv, R.drawable.btp);
                        } else {
                            string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.kc2);
                            remoteViews2.setImageViewResource(R.id.kfv, R.drawable.btq);
                        }
                        remoteViews2.setTextViewText(R.id.kg7, string);
                        remoteViews2.setImageViewBitmap(R.id.kfq, i2Var.y(str4));
                        remoteViews2.setImageViewResource(R.id.pjk, R.drawable.btt);
                    } else {
                        string = intent.getBooleanExtra("Voip_VideoCall", true) ? com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.kc3) : com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.kc2);
                        if (!eo.h.c(31) || com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion < 31) {
                            remoteViews2 = new RemoteViews(com.tencent.mm.sdk.platformtools.a3.f181961b, R.layout.d4p);
                            remoteViews2.setTextViewText(R.id.pjm, com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.wp));
                            remoteViews2.setTextViewText(R.id.kfu, string);
                        } else {
                            remoteViews2 = new RemoteViews(com.tencent.mm.sdk.platformtools.a3.f181961b, R.layout.ed1);
                            remoteViews2.setTextViewText(R.id.kfu, string);
                        }
                    }
                    str3 = strC + string;
                    remoteViews = remoteViews2;
                } else {
                    z26 = z37;
                    j17 = j26;
                    str3 = "";
                    remoteViews = null;
                }
                if (z26) {
                    intent.setFlags(603979776);
                    intent.addFlags(268435456);
                }
                if (Build.VERSION.SDK_INT < 29 || !(!com.tencent.mm.app.x.INSTANCE.f51246n || i2Var.u() || i2Var.v())) {
                    obj2 = null;
                } else {
                    i2Var.f166596w = j17;
                    obj2 = null;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "start channel ring, now:" + i2Var.f166596w, null);
                }
                if (z36) {
                    obj3 = obj2;
                    z27 = z36;
                    context5 = context4;
                } else {
                    context5 = context4;
                    if (i2.j(context5, z29) && i2Var.f166598y && com.tencent.mm.app.x.INSTANCE.f51246n && !i2Var.u() && !i2Var.v()) {
                        if (rg0.j1.a()) {
                            i2Var.f166589p = false;
                            i2Var.f166590q = false;
                        }
                        PString pString = new PString();
                        PBool pBool = new PBool();
                        PBool pBool2 = new PBool();
                        PInt pInt = new PInt();
                        PLong pLong = new PLong();
                        pString.value = str4;
                        pBool.value = z36;
                        pBool2.value = z29;
                        pInt.value = nd4.n0.c(pBool.value, z29);
                        pLong.value = j19;
                        int iM = yc4.v.fa().m();
                        yc4.a aVarT = yc4.v.fa().t(context5, pString, pBool, pBool2, pInt, pLong, ((or2.e) bv4.n0.c(or2.e.class)).Yb(intent));
                        if (aVarT != null) {
                            bd4.c1 c1Var = i2Var.f166597x;
                            WeakReference weakReference = new WeakReference(aVarT);
                            c1Var.getClass();
                            c1Var.C = weakReference;
                            z27 = z36;
                            z28 = false;
                            obj3 = obj2;
                            ((rd5.t0) rd5.t0.f344539d).B(new q2(i2Var, j19, context5, intent, iM, z29, str4));
                        } else {
                            obj3 = obj2;
                            z27 = z36;
                            z28 = false;
                        }
                        if (tl3.f0.j() && eo.e0.g()) {
                            com.tencent.mm.sdk.platformtools.a3.f181960a.grantUriPermission("com.android.systemui", com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, r6.j(new File(tl3.i0.j(str4).h()))), 1);
                        }
                        boolean z38 = z27;
                        jd4.u.f279538a.c(z28, z38);
                        i2Var.E(7);
                        if (z38 && !ProcessUIStartedStateOwner.INSTANCE.isForeground()) {
                            ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).Fa(j19);
                            return obj3;
                        }
                    }
                    obj3 = obj2;
                    z27 = z36;
                }
                z28 = false;
                i2Var.f166598y = false;
                ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).sa(String.valueOf(j19), 3, 1);
                ((eb0.a) ((fb0.e) bv4.n0.c(fb0.e.class))).aa(context5, intent, remoteViews, str3, intent.getComponent().getClassName(), true, tl3.i0.h(str4), true, true);
                if (tl3.f0.j()) {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.grantUriPermission("com.android.systemui", com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, r6.j(new File(tl3.i0.j(str4).h()))), 1);
                }
                boolean z382 = z27;
                jd4.u.f279538a.c(z28, z382);
                i2Var.E(7);
                return z382 ? obj3 : obj3;
            }
        });
    }

    public void N(Context context, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "startVoiceCall, toUser:" + str, null);
        if (x8.K0(str)) {
            return;
        }
        if (System.currentTimeMillis() - this.f166582i >= 2000 || System.currentTimeMillis() - this.f166582i <= 0) {
            if (System.currentTimeMillis() - this.f166585l < this.f166586m && System.currentTimeMillis() - this.f166585l > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "fail! cuz overloadInterval fail!", null);
                tw4.e1.m(context, R.string.kd9, R.string.kdo, null);
                return;
            }
            this.f166582i = System.currentTimeMillis();
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true) == null) {
                return;
            }
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).r2()) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                r1Var.g(context.getString(R.string.kcr));
                r1Var.n(context.getString(R.string.vi));
                r1Var.l(new i2$$b());
                r1Var.o();
                return;
            }
            g1 g1Var = this.f166574a.f166394a;
            if (2 != g1Var.f166456b) {
                g1Var.f166456b = 2;
            }
            ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).da(String.valueOf(n()), 1);
            M(context, str, n(), true, false, false);
            VoipEvent voipEvent = new VoipEvent();
            voipEvent.f52286g.f214525b = 7;
            voipEvent.e();
        }
    }

    public void O(int i16, boolean z16) {
        this.f166574a.f166394a.I(i16, z16);
    }

    public int P(boolean z16) {
        v2protocal v2protocalVar = this.f166574a.f166394a.f166478x;
        int iE = z16 ? v2protocalVar.E(412) : v2protocalVar.E(413);
        if (iE < 0) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "voipContext tryMuteMicrophone ret:" + iE);
        }
        return iE;
    }

    public int Q(boolean z16) {
        v2protocal v2protocalVar = this.f166574a.f166394a.f166478x;
        int iE = z16 ? v2protocalVar.E(401) : v2protocalVar.E(402);
        if (iE < 0) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "voipContext trySwitchSpeakerPhone ret:" + iE);
        }
        return iE;
    }

    public void R() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "unRegister and remove all notification and voip foreground service", null);
        yc4.v.fa().I(false, this.f166579f, this.f166574a.f166414u);
        if (!this.f166577d) {
            nd4.z zVar = this.D;
            if (zVar != null) {
                ((nd4.m0) zVar).j();
                ((nd4.m0) this.D).f();
                this.D = null;
            }
            vd4.p1 p1Var = this.E;
            if (p1Var != null) {
                p1Var.n();
                this.E = null;
            }
        }
        boolean z16 = true;
        this.f166598y = true;
        jd4.s sVar = jd4.s.f279527a;
        jd4.r rVar = jd4.s.f279529c;
        if (rVar.f279525d == 1) {
            rVar.f279522a = 1;
            rVar.f279526e = System.currentTimeMillis() - jd4.s.f279528b;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.i2$$a
            @Override // java.lang.Runnable
            public final void run() {
                bd4.c1 c1Var = this.f166600d.f166597x;
                c1Var.getClass();
                bd4.z0.c(c1Var, false, false, false, 7, null);
            }
        });
        this.f166580g = false;
        this.f166596w = 0L;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "unbindVoiceServiceIfNeed", new Object[0]);
        if (eo.h.c(26)) {
            try {
                Intent intent = new Intent();
                intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, VoipNewForegroundService.class);
                com.tencent.mm.sdk.platformtools.a3.f181960a.stopService(intent);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipService", e16, "unBind vidoeforeground error: %s", e16.getMessage());
                z16 = false;
            }
            if (z16) {
                this.f166591r = false;
            }
        }
        G();
        E(11);
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(40);
        fd4.f.f227957a.d();
    }

    public int S(byte[] bArr, int i16, int i17, int i18, int i19, byte[] bArr2, int i26, int i27, int i28, int i29) {
        i1 i1Var = this.f166574a.f166394a.A;
        if (i1Var.f166546c != 3) {
            g1 g1Var = i1Var.f166547d;
            if (g1Var.f166478x.U1) {
                if (g1Var.t()) {
                    return g1Var.f166478x.videoRorate90D(bArr, i16, i17, i18, i19, bArr2, i26, i27, i28, i29);
                }
                return -2;
            }
        }
        return -1;
    }

    public int a(boolean z16, boolean z17) {
        e3 e3Var = this.f166574a;
        e4 e4Var = e3Var.f166418y;
        if (e4Var != null) {
            nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "devincdai: voip reset timecount");
            e4Var.d();
            e4Var.c(60000L, 60000L);
        }
        e4 e4Var2 = e3Var.D;
        if (!e4Var2.e()) {
            e4Var2.d();
        }
        g1 g1Var = e3Var.f166394a;
        l1 l1Var = g1Var.f166478x.Q1;
        l1Var.getClass();
        l1Var.S = System.currentTimeMillis();
        nd4.d0.a("MicroMsg.VoipDailReport", "devin:acceptCallTime:" + l1Var.S);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "accept onlyAudio:" + z16, null);
        if (g1Var.f166454a == 3) {
            v2protocal v2protocalVar = g1Var.f166478x;
            if (v2protocalVar.f166832q != 0) {
                LinkedList linkedList = new LinkedList();
                g1Var.f(linkedList);
                v2protocalVar.f166842t0 += "|answer:" + v2protocalVar.f166827o0 + ":" + v2protocalVar.f166830p0;
                nd4.d0.a("MicroMsg.Voip.VoipServiceEx", eo.k.c() + "accept invite, roomid:" + v2protocalVar.f166832q + " nic list size:" + linkedList.size());
                e3Var.C.c(50000L, 50000L);
                l1 l1Var2 = v2protocalVar.Q1;
                l1Var2.a();
                ed4.g gVar = new ed4.g(1, v2protocalVar.f166802g, v2protocalVar.f166832q, v2protocalVar.field_peerId, v2protocalVar.field_capInfo, v2protocalVar.f166841t, z16, z17, linkedList);
                l1Var2.getClass();
                l1Var2.M = System.currentTimeMillis();
                if (v2protocalVar.f166846u1) {
                    g1Var.y(1);
                    e4 e4Var3 = e3Var.f166419z;
                    if (!e4Var3.e()) {
                        e4Var3.d();
                    }
                    long j16 = v2protocalVar.f166849v1 * 1000;
                    e4Var3.c(j16, j16);
                }
                gVar.O();
                g1Var.D(4);
                g1Var.A.f166546c = 1;
                g1Var.f166461g = true;
                return 0;
            }
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to accept with roomid = 0. ");
        } else {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to accept with calling, status =" + g1Var.f166454a);
        }
        return -1;
    }

    public void b(String str, boolean z16, boolean z17, long j16) {
        boolean z18 = false;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "bindVoipForegroundIfNeed", new Object[0]);
        if (!eo.h.c(26) || this.f166591r) {
            return;
        }
        if (z16) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (!z16) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("isRecalled", z17);
        intent.putExtra("Voip_User", str);
        intent.putExtra("Voip_CallRoomKey", j16);
        intent.putExtra("Voip_VideoCall", z16);
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, VoipNewForegroundService.class);
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.startService(intent);
            z18 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipService", e16, "using start foreground service to bindVoipForegroundIfNeed error: %s", e16.getMessage());
        }
        if (z18) {
            this.f166591r = true;
        }
    }

    public int c() {
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279491i;
        e3 e3Var = this.f166574a;
        StringBuilder sb6 = new StringBuilder("cancelCallByPhoneInter, roomId:");
        g1 g1Var = e3Var.f166394a;
        sb6.append(g1Var.f166478x.f166832q);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", sb6.toString(), null);
        v2protocal v2protocalVar = g1Var.f166478x;
        if (v2protocalVar.f166832q == 0) {
            return -1;
        }
        l1 l1Var = v2protocalVar.Q1;
        l1Var.f166663a = 102;
        l1Var.f166676m = 6;
        if (yc4.v.fa().f166575b != null) {
            v2protocalVar.Q1.Z = ((d0) yc4.v.fa().f166575b).P;
            v2protocalVar.Q1.X = ((d0) yc4.v.fa().f166575b).M / 1000;
            v2protocalVar.Q1.Y = ((d0) yc4.v.fa().f166575b).N / 1000;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11521, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 3, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()));
        return e3Var.b(3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0043, code lost:
    
        if ((r14 == 2) != false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(java.lang.String r13, int r14) {
        /*
            r12 = this;
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_voip_newsimulcall_switch
            oy1.e r0 = (oy1.e) r0
            r2 = 0
            boolean r0 = r0.Na(r1, r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "danial:[simucall]checkSimulBeforeCall bNewSimulCallSwitch:%b "
            java.lang.String r4 = "MicroMsg.Voip.VoipService"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r1)
            if (r0 == 0) goto L7e
            com.tencent.mm.plugin.voip.model.e3 r0 = r12.f166574a
            r7 = 0
            r9 = -1
            r10 = -1
            r5 = r12
            r6 = r13
            r8 = r14
            int r13 = r5.g(r6, r7, r8, r9, r10)
            r0.f166401h = r13
            com.tencent.mm.plugin.voip.model.e3 r13 = r12.f166574a
            int r14 = r13.f166401h
            r0 = 1
            if (r14 != r0) goto L3a
            r1 = r0
            goto L3b
        L3a:
            r1 = r2
        L3b:
            if (r1 != 0) goto L45
            r1 = 2
            if (r14 != r1) goto L42
            r14 = r0
            goto L43
        L42:
            r14 = r2
        L43:
            if (r14 == 0) goto L7e
        L45:
            int r13 = r13.f166402i
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            com.tencent.mm.plugin.voip.model.e3 r14 = r12.f166574a
            int r14 = r14.f166401h
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r14}
            java.lang.String r14 = "danial[simucall]giveup call-out, turn to auto-accept call-in! finalroomType:%d, simuCallRole:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r14, r13)
            com.tencent.mm.plugin.voip.model.e3 r13 = r12.f166574a
            com.tencent.mm.plugin.voip.model.g1 r13 = r13.f166394a
            com.tencent.mm.plugin.voip.model.v2protocal r13 = r13.f166478x
            boolean r14 = r13.U1
            if (r14 != 0) goto L72
            int r13 = r13.B()
            if (r13 >= 0) goto L72
            java.lang.String r13 = "Failed to init v2protocol."
            nd4.d0.b(r4, r13)
            return r2
        L72:
            com.tencent.mm.plugin.voip.model.e3 r13 = r12.f166574a
            com.tencent.mm.plugin.voip.model.g1 r14 = r13.f166394a
            com.tencent.mm.plugin.voip.model.l3 r14 = r14.f166480z
            int r13 = r13.f166402i
            r14.C(r13)
            return r0
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i2.d(java.lang.String, int):boolean");
    }

    public int e(int i16, long j16, int i17) {
        e3 e3Var = this.f166574a;
        int i18 = -1;
        if (e3Var.f166394a.p()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "steve:[simucall] try to cancel my invite due to Simulcall(callee), roomId:%s, roomKey:%s, roomType:%d, inviteId:%d", Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17), Integer.valueOf(e3Var.f166394a.f166478x.f166844u));
            synchronized (e3Var.f166395b) {
                if (i16 != 0) {
                    if (e3Var.f166394a.f166478x.f166844u != 0) {
                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j0.h(i16));
                        v2protocal v2protocalVar = e3Var.f166394a.f166478x;
                        new ed4.i(i16, j16, v2protocalVar.f166808i, "", v2protocalVar.f166844u, 2, iCurrentTimeMillis, v2protocalVar.K).O();
                        i18 = 0;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11521, true, true, Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17), 2, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "steve:[simucall] voipcancelinvite sent!", null);
                    }
                }
                nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "steve:[simucall] Failed to cancel call with roomid = 0 and inviteId = 0 ");
            }
        } else {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "steve:[simucall]Failed to cancel call ,as not in calling.");
        }
        return i18;
    }

    public void f(Context context, l3 l3Var) {
        g1 g1Var = this.f166574a.f166394a;
        if (context != g1Var.f166479y || l3Var != g1Var.f166480z) {
            nd4.d0.a("MicroMsg.Voip.VoipServiceEx", "cannot detach other's ui.");
            return;
        }
        g1Var.f166479y = null;
        g1Var.f166480z = l3.C0;
        nd4.d0.a("MicroMsg.Voip.VoipServiceEx", "detach ui........");
    }

    public void finalize() throws Throwable {
        nd4.z zVar = this.D;
        if (zVar != null) {
            ((nd4.m0) zVar).j();
            ((nd4.m0) this.D).f();
            this.D = null;
        }
        vd4.p1 p1Var = this.E;
        if (p1Var != null) {
            p1Var.n();
            this.E = null;
        }
        e3 e3Var = this.f166574a;
        e3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "stop", null);
        e3Var.n();
        e3Var.f166394a.getClass();
        this.f166574a = null;
        this.f166580g = false;
        rg0.j1.n().d(this.A);
        ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).Ba(2, this.B);
        super.finalize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int g(String str, boolean z16, int i16, int i17, long j16) {
        b3 b3Var;
        String str2;
        String str3;
        int i18;
        int i19;
        String strS = nt0.w1.s();
        e3 e3Var = this.f166574a;
        b3 b3Var2 = e3Var.f166404k;
        if (b3Var2 != null && (b3Var = e3Var.f166403j) != null) {
            if (z16) {
                b3Var2.a();
                b3 b3Var3 = this.f166574a.f166404k;
                b3Var3.f166283a = str;
                b3Var3.f166284b = strS;
                b3Var3.f166285c = i16;
                b3Var3.f166286d = i17;
                b3Var3.f166287e = j16;
            } else {
                b3Var.a();
                b3 b3Var4 = this.f166574a.f166403j;
                b3Var4.f166283a = strS;
                b3Var4.f166284b = str;
                b3Var4.f166285c = i16;
                b3Var4.f166286d = i17;
                b3Var4.f166287e = j16;
            }
            if (z16) {
                str3 = this.f166574a.f166403j.f166284b;
                str2 = str;
            } else {
                str2 = this.f166574a.f166404k.f166283a;
                str3 = str;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "danial:[simucall] isCallin %b, myname:%s, remoteName:%s, inviteType:%d, roomid:%d", Boolean.valueOf(z16), strS, str, Integer.valueOf(i16), Integer.valueOf(i17));
            if (str2 != null && str3 != null) {
                boolean zEquals = str3.equals(str2);
                if (this.f166574a.f166394a == null) {
                    return -1;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]  mutualCalling:%s", Boolean.valueOf(zEquals));
                if (!zEquals) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall] myInviteName:%s, mutualCalling:%s", str3, Boolean.valueOf(zEquals));
                    return -1;
                }
                if (this.f166575b == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "mVoipMgr is null", null);
                    return -1;
                }
                this.f166574a.f166400g = true;
                int i26 = (str3.compareTo(strS) < 0 || str3.contains("@")) ? 1 : 2;
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "danialguo: callout and setmyself callee", null);
                    i26 = 2;
                }
                e3 e3Var2 = this.f166574a;
                e3Var2.f166394a.f166478x.R1 |= 2;
                if (z16) {
                    i18 = !((d0) this.f166575b).f166337s ? 1 : 0;
                } else {
                    i16 = e3Var2.f166404k.f166285c;
                    i18 = i16;
                }
                int i27 = (i16 == 1 || i18 == 1) ? 1 : 0;
                if (((d0) this.f166575b).f166337s && i27 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]audio room, close camera first! myInviteType:%d, finalRoomType:%d", Integer.valueOf(i18), Integer.valueOf(i27));
                    this.f166574a.f166415v = false;
                    H();
                    this.f166574a.f166394a.f166480z.N(1);
                }
                e3 e3Var3 = this.f166574a;
                e3Var3.f166402i = i27;
                e3Var3.f166394a.f166478x.K = i27;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]myInviteName:%s, mutualCalling:%s,caller:%d,myInviteType:%d,finalType:%d", str3, Boolean.valueOf(zEquals), Integer.valueOf(i26), Integer.valueOf(i18), Integer.valueOf(i27));
                if (i26 == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall] i'm callee, cancel my previous invite!", null);
                    v2protocal v2protocalVar = this.f166574a.f166394a.f166478x;
                    if (v2protocalVar != null && (i19 = v2protocalVar.f166832q) != 0) {
                        long j17 = v2protocalVar.f166841t;
                        if (j17 != 0 && i19 != i17) {
                            e(i19, j17, i18);
                        }
                    }
                    this.f166575b.n(false, i27 ^ 1);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall] i'm caller, do NOT answer others' invite!", null);
                }
                return i26;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "steve:[simucall] name null! myname:%s, remoteInviteName:%s, myInviteName:%s", strS, str2, str3);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    public void h(op6 op6Var) {
        int i16;
        boolean z16;
        ?? r142;
        if (this.f166574a.f166394a.f166478x.R1 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]doTaskCallin simulcall already processed, return! VoipGetRoomInfoResp roomid:%d, roomType:%d, mProtocol.roomId:%d, iSimulCallStatus:%d ", Integer.valueOf(op6Var.f406720d), Integer.valueOf(op6Var.f406726m), Integer.valueOf(this.f166574a.f166394a.f166478x.f166832q), Integer.valueOf(this.f166574a.f166394a.f166478x.R1));
            return;
        }
        int i17 = op6Var.f406726m;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_newsimulcall_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]doTaskCallin bNewSimulCallSwitch:%b ", Boolean.valueOf(zNa));
        if (zNa) {
            this.f166574a.f166401h = g(op6Var.f406725i, true, op6Var.f406726m, op6Var.f406720d, op6Var.f406721e);
            e3 e3Var = this.f166574a;
            if (e3Var.f166400g) {
                op6Var.f406726m = e3Var.f166402i;
            }
        }
        e3 e3Var2 = this.f166574a;
        if (e3Var2.f166401h == 1) {
            if (!e3Var2.f166394a.E) {
                e3Var2.d(op6Var.f406720d, op6Var.f406721e, 5, null, null, op6Var.f406725i);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]doTaskCallin simulcall caller send ack roomid:%d, finalRoomType:%d, orgRoomType:%d ", Integer.valueOf(op6Var.f406720d), Integer.valueOf(op6Var.f406726m), Integer.valueOf(i17));
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11525, true, true, Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(i17), 6, Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (!ho.b.q() && !com.tencent.mm.app.x.INSTANCE.f51246n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "NotificationConfig.isNewVoipMsgNotification() is false and is not in foreground, now return.", null);
            if (this.f166592s == null && this.C.e()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "voipGetRoomInfoResp is null and time is stopped.", null);
                this.f166592s = op6Var;
                this.f166574a.f166394a.D = op6Var;
                this.C.c(2000L, 2000L);
                this.f166593t = System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:voip roominfo stored!! roomid:%d, roomkey:%s, time:%d", Integer.valueOf(this.f166592s.f406720d), Long.valueOf(this.f166592s.f406721e), Integer.valueOf(this.f166592s.f406722f));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 4L, 1L, false);
                nd4.d0.i(0);
                return;
            }
            return;
        }
        String str = op6Var.f406725i;
        String strS = nt0.w1.s();
        int i18 = op6Var.f406726m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "doTaskCallin self:%s talker:%s type:%d roomid:%d, roomkey:%s, time:%d", strS, str, Integer.valueOf(i18), Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406722f));
        e3 e3Var3 = this.f166574a;
        e3Var3.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "isOutCallReady", null);
        if (((e3Var3.f166394a.f166456b == 2) && e3Var3.f166416w) || (this.f166574a.f166394a.p() && !this.f166574a.f166400g)) {
            if (this.f166574a.e() != op6Var.f406720d) {
                long jF = this.f166574a.f();
                long j16 = op6Var.f406721e;
                if (jF != j16) {
                    op6 op6Var2 = this.f166599z.f166710n;
                    int i19 = op6Var2 != null ? op6Var2.f406720d : 0;
                    int i26 = op6Var.f406720d;
                    if (i19 != i26) {
                        if ((op6Var2 != null ? op6Var2.f406721e : 0L) != j16) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "doTaskCallIn processing, response busy, %s %s", Integer.valueOf(i26), Long.valueOf(op6Var.f406721e));
                            this.f166574a.d(op6Var.f406720d, op6Var.f406721e, 2, null, null, str);
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "doTaskCallin invite ignor because voip busy:roomid " + op6Var.f406720d, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.q(11525, true, true, Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406726m), 2, Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            g0Var.q(11526, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 7);
            nd4.d0.i(0);
            return;
        }
        if (p5.fa()) {
            this.f166574a.d(op6Var.f406720d, op6Var.f406721e, 3, null, null, str);
            e3 e3Var4 = this.f166574a;
            e3Var4.f166394a.f166478x.Q1.f166682s = 4;
            e3Var4.l(6, 0, "", 0, null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "doTaskCallin invite ignor because telephone busy:roomid " + op6Var.f406720d, null);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.q(11525, true, true, Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406726m), 3, Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            g0Var2.q(11526, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 7);
            nd4.d0.i(0);
            return;
        }
        this.f166574a.c();
        e3 e3Var5 = this.f166574a;
        if (e3Var5.f166401h == 2) {
            g1 g1Var = e3Var5.f166394a;
            v2protocal v2protocalVar = g1Var.f166478x;
            if (v2protocalVar.f166832q != op6Var.f406720d) {
                g1Var.f166462h = true;
                g1Var.f166464j = false;
                g1Var.f166463i = false;
                v2protocalVar.M0 = 0;
                v2protocalVar.L0 = 0;
                g1Var.D(3);
                g1 g1Var2 = this.f166574a.f166394a;
                v2protocal v2protocalVar2 = g1Var2.f166478x;
                v2protocalVar2.f166832q = op6Var.f406720d;
                v2protocalVar2.f166841t = op6Var.f406721e;
                v2protocalVar2.K = op6Var.f406726m;
                v2protocalVar2.f166838s = 1;
                g1Var2.D = op6Var;
                if (!g1Var2.E) {
                    g1Var2.f166480z.C(i18);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:[simucall]doTaskCallin simulcall callee, auto accept! mProtocol.roomId=%d, roomInfo.roomId=%d", Integer.valueOf(this.f166574a.f166394a.f166478x.f166832q), Integer.valueOf(op6Var.f406720d));
                }
                k0 k0VarZ = z();
                j0 j0Var = j0.f166632a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "updateRoomInfo: " + k0VarZ, null);
                k0 k0Var = new k0(0L, k0VarZ.f166644b, k0VarZ.f166645c, k0VarZ.f166646d, k0VarZ.f166647e, k0VarZ.f166648f);
                j0 j0Var2 = j0.f166632a;
                jb jbVarF = j0Var2.f(k0Var);
                if (jbVarF != null) {
                    StringBuilder sb6 = new StringBuilder("updateRoomInfo: update roomid from ");
                    sb6.append(jbVarF.V0());
                    sb6.append(" to ");
                    long j17 = k0VarZ.f166643a;
                    sb6.append(j17);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", sb6.toString(), null);
                    jbVarF.C1(j17);
                    jbVarF.G1(k0VarZ.f166644b);
                    jbVarF.A1(!k0VarZ.f166647e ? 1 : 0);
                    j0Var2.u(jbVarF);
                    return;
                }
                return;
            }
            return;
        }
        if (!e3Var5.p(op6Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "doTaskCallin setInviteContent failed!", null);
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.q(11525, true, true, Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406726m), 5, Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            g0Var3.q(11526, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 7);
            nd4.d0.i(0);
            return;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true) == null) {
            this.f166574a.d(op6Var.f406720d, op6Var.f406721e, 4, null, null, str);
            this.f166574a.l(6, 0, "", 0, null);
            int i27 = op6Var.f406720d;
            com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var4.q(11525, true, true, Integer.valueOf(i27), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406726m), 4, Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            g0Var4.q(11526, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 7);
            nd4.d0.i(0);
            return;
        }
        if (1 == i18 || i18 == 0) {
            try {
                i16 = 11525;
                z16 = true;
            } catch (Exception unused) {
                i16 = 11525;
                z16 = true;
            }
            try {
                M(context, str, this.f166574a.f(), false, i18 == 0, true);
                e3 e3Var6 = this.f166574a;
                r142 = true;
                if (e3Var6 != null) {
                    e3Var6.f166396c = op6Var.f406720d;
                    e4 e4Var = e3Var6.D;
                    if (!e4Var.e()) {
                        e4Var.d();
                    }
                    e4Var.c(70000L, 70000L);
                    r142 = true;
                }
            } catch (Exception unused2) {
                nd4.d0.i(2);
                r142 = z16;
                e3 e3Var7 = this.f166574a;
                int i28 = op6Var.f406720d;
                long j18 = op6Var.f406721e;
                v2protocal v2protocalVar3 = e3Var7.f166394a.f166478x;
                e3Var7.d(i28, j18, 1, v2protocalVar3.field_peerId, v2protocalVar3.field_capInfo, str);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.q(i16, r142, r142, Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406726m), Integer.valueOf((int) r142), Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            }
        } else {
            i16 = 11525;
            r142 = 1;
        }
        e3 e3Var72 = this.f166574a;
        int i282 = op6Var.f406720d;
        long j182 = op6Var.f406721e;
        v2protocal v2protocalVar32 = e3Var72.f166394a.f166478x;
        e3Var72.d(i282, j182, 1, v2protocalVar32.field_peerId, v2protocalVar32.field_capInfo, str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(i16, r142, r142, Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406726m), Integer.valueOf((int) r142), Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
    }

    public int i(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, int i26, boolean z16) {
        ByteBuffer byteBuffer2;
        int i27;
        int i28;
        int iA;
        int i29;
        int i36;
        i1 i1Var = this.f166574a.f166394a.A;
        if (i1Var.f166546c != 2 || !i1Var.f166547d.t()) {
            return 0;
        }
        if (i18 == 1 || i19 == 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipDeviceHandler", "error w and h param! w: " + i18 + ", h: " + i19, null);
            return 0;
        }
        i1Var.f166547d.f166478x.E1++;
        if (i1Var.f166554k) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "steve: StopHWEnc!!!", null);
            g1 g1Var = i1Var.f166547d;
            g1Var.f166478x.f166786a2 = false;
            i1Var.f166553j = false;
            i1Var.f166554k = false;
            if (g1Var.N) {
                g1Var.x(1);
            }
            i1Var.f166547d.b(8, true, true);
            i1Var.f166547d.b(4, true, true);
        }
        boolean z17 = i1Var.f166553j;
        v2protocal v2protocalVar = i1Var.f166547d.f166478x;
        if (!v2protocalVar.f166786a2 || v2protocalVar.V1 == null) {
            i1Var.f166553j = false;
        } else {
            if (!z16) {
                i1Var.f166547d.f166478x.V1.b();
            }
            boolean zEqualsIgnoreCase = i1Var.f166547d.f166478x.V1.f166516c.equalsIgnoreCase("video/avc");
            boolean zEqualsIgnoreCase2 = i1Var.f166547d.f166478x.V1.f166516c.equalsIgnoreCase("video/hevc");
            i1Var.f166558o = zEqualsIgnoreCase;
            i1Var.f166557n = zEqualsIgnoreCase2;
            boolean z18 = 1 == (i1Var.f166547d.f166478x.V1.C.f166499j & 1);
            i1Var.f166553j = (zEqualsIgnoreCase2 && z18) || (zEqualsIgnoreCase && z18 && i1Var.f166547d.f166478x.V1.C.f166498i >= 6);
        }
        nd4.a0.f310378a.a(!i1Var.f166553j);
        if (z17 && !i1Var.f166553j && i1Var.f166547d.f166478x.V1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "StopThread, oldHWEncUsing: " + z17 + ", mIsHWEncUsing: " + i1Var.f166553j, null);
            i1Var.f166547d.f166478x.V1.f();
        }
        v2protocal v2protocalVar2 = i1Var.f166547d.f166478x;
        int i37 = v2protocalVar2.f166783a;
        int i38 = v2protocalVar2.f166787b;
        if (i18 > i37) {
            i37 = i18;
        }
        v2protocalVar2.f166783a = i37;
        if (i18 > i38) {
            i38 = i19;
        }
        v2protocalVar2.f166787b = i38;
        System.currentTimeMillis();
        v2protocal v2protocalVar3 = i1Var.f166547d.f166478x;
        int i39 = v2protocalVar3.E1;
        if (!i1Var.f166553j || v2protocalVar3.V1 == null) {
            if (i18 <= 1 || i19 <= 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipDeviceHandler", "error w and h param! w: " + i18 + ", h: " + i19, null);
                return 0;
            }
            int i46 = i1Var.f166559p;
            if ((i46 >> 8) != 0) {
                int i47 = i46 & (-257);
                i1Var.f166559p = i47;
                i1Var.f166547d.f166480z.B(i47);
            }
            boolean z19 = x8.f182599a;
            SystemClock.elapsedRealtime();
            if (i26 == 2) {
                ByteBuffer byteBuffer3 = i1Var.W;
                if (byteBuffer3 == null || byteBuffer3.capacity() < byteBuffer.capacity()) {
                    i1Var.W = ByteBuffer.allocateDirect(byteBuffer.capacity());
                }
                i1Var.W.clear();
                byteBuffer.clear();
                i1Var.W.put(byteBuffer).rewind();
                byteBuffer2 = i1Var.W;
            } else {
                byteBuffer2 = byteBuffer;
            }
            if (byteBuffer2 != null) {
                return i1Var.f166547d.f166478x.videoEncodeToSend2(byteBuffer2, i16, i18, i19, i17);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipDeviceHandler", "in put buffer is null!", null);
            return 0;
        }
        int i48 = i1Var.f166559p;
        if (1 != (i48 >> 8)) {
            int i49 = i48 | 256;
            i1Var.f166559p = i49;
            i1Var.f166547d.f166480z.B(i49);
        }
        if (i1Var.f166547d.f166478x.V1 == null) {
            return 0;
        }
        if (i26 == 1) {
            if (z16) {
                i29 = i1Var.f166547d.f166478x.V1.F;
                i36 = i1Var.f166547d.f166478x.V1.G;
            } else {
                if (i18 <= 1 || i19 <= 1) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipDeviceHandler", "error w and h param! w: " + i18 + ", h: " + i19, null);
                    return 0;
                }
                i29 = i18;
                i36 = i19;
            }
            iA = i1Var.f166547d.f166478x.V1.a(byteBuffer, i29, i36, i17, false);
        } else if (i26 == 2) {
            iA = 0;
        } else {
            if (z16) {
                i27 = i1Var.f166547d.f166478x.V1.F;
                i28 = i1Var.f166547d.f166478x.V1.G;
            } else {
                if (i18 <= 1 || i19 <= 1) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipDeviceHandler", "error w and h param! w: " + i18 + ", h: " + i19, null);
                    return 0;
                }
                i27 = i18;
                i28 = i19;
            }
            iA = i1Var.f166547d.f166478x.V1.a(byteBuffer, i27, i28, i17, true);
        }
        i1Var.W = null;
        if (iA >= 0) {
            return 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "StopHWEnc!! hw encoder error: " + iA + "old:" + i1Var.f166547d.N, null);
        g1 g1Var2 = i1Var.f166547d;
        if (g1Var2.N) {
            g1Var2.x(1);
        }
        if (i1Var.f166558o) {
            i1Var.f166555l = true;
            i1Var.f166547d.b(8, true, true);
            return 0;
        }
        if (i1Var.f166557n) {
            i1Var.f166556m = true;
            i1Var.f166547d.b(4, true, true);
            return 0;
        }
        if (!i1Var.f166555l || !i1Var.f166556m) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "steve: StopHWEnc!!!", null);
        i1Var.f166547d.f166478x.f166786a2 = false;
        i1Var.f166553j = false;
        i1Var.f166554k = false;
        return 0;
    }

    public void k() {
        this.f166574a.f166394a.A.a();
    }

    public hd4.c l(String type) {
        if (!nd4.b0.f310396m) {
            id4.b bVarAa = yc4.v.aa();
            bVarAa.getClass();
            kotlin.jvm.internal.o.g(type, "type");
            return (hd4.c) bVarAa.f269432l.get(type);
        }
        vd4.p1 p1Var = this.E;
        if (p1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "current mVoipRenderMgr is null", new Object[0]);
            return null;
        }
        p1Var.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        hd4.c cVar = (hd4.c) p1Var.B.get(type + '_' + p1Var.C);
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPRenderMgr", "gainThread " + type + " is null", null);
        }
        return cVar;
    }

    public int m() {
        return this.f166574a.e();
    }

    public long n() {
        return this.f166574a.f();
    }

    public long o() {
        return this.f166574a.f166394a.f166478x.K;
    }

    public float p(boolean z16) {
        try {
            i2 i2VarFa = yc4.v.fa();
            byte[] bArr = z16 ? i2VarFa.f166574a.f166394a.f166478x.field_capInfo : i2VarFa.f166574a.f166394a.f166478x.f166850w;
            if (bArr == null) {
                return 0.74766356f;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            if (byteBufferWrap.getInt() > 65535) {
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            }
            byteBufferWrap.getShort();
            byteBufferWrap.getShort();
            float f16 = byteBufferWrap.getInt() / 100.0f;
            if (f16 != 0.0f) {
                return f16;
            }
            return 0.74766356f;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "update failed: " + e16.getMessage(), null);
            return 0.74766356f;
        }
    }

    public yc4.a q() {
        return this.f166575b;
    }

    public int r() {
        int i16;
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279487e;
        jd4.u uVar = jd4.u.f279538a;
        jd4.u.f279545h = System.currentTimeMillis();
        e3 e3Var = this.f166574a;
        e3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "hangUp", null);
        g1 g1Var = e3Var.f166394a;
        v2protocal v2protocalVar = g1Var.f166478x;
        if (v2protocalVar.f166832q == 0) {
            g1Var.A.j();
            g1Var.i();
            e3Var.n();
        } else {
            int i17 = g1Var.f166454a;
            if (i17 == 1) {
                i16 = 0;
            } else {
                i16 = 2;
                if (i17 == 2 || i17 == 3) {
                    i16 = 1;
                } else if (i17 != 4) {
                    i16 = 3;
                }
            }
            v2protocalVar.Q1.f166663a = i16;
            e3Var.g(1);
        }
        return 0;
    }

    public int s(int i16) {
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279491i;
        e3 e3Var = this.f166574a;
        e3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "hangUpByPhoneInter", null);
        g1 g1Var = e3Var.f166394a;
        v2protocal v2protocalVar = g1Var.f166478x;
        if (v2protocalVar.f166832q == 0) {
            g1Var.A.j();
            e3Var.n();
        } else {
            l1 l1Var = v2protocalVar.Q1;
            l1Var.f166663a = 109;
            l1Var.f166682s = i16;
            e3Var.g(5);
        }
        c0 c0Var = this.f166599z;
        c0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoipIncomingCallManager", "hangUpByPhoneOrAppInter, interType:" + i16, null);
        bd4.z0.c(c0Var.f166703d, true, false, false, 2, null);
        c0Var.D();
        return 0;
    }

    public yc4.a t(Context context, PString pString, PBool pBool, PBool pBool2, PInt pInt, PLong pLong, String str) {
        String str2;
        if (this.f166575b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "voipMgr is not null", null);
            yc4.a aVar = this.f166575b;
            d0 d0Var = (d0) aVar;
            pString.value = d0Var.f166331p;
            pBool.value = d0Var.f166336r;
            pBool2.value = d0Var.f166337s;
            pInt.value = aVar.i();
            return this.f166575b;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "pToUser before is %s and after is %s", pString.value, this.f166574a.f166414u);
        e3 e3Var = this.f166574a;
        String str3 = e3Var.f166414u;
        pString.value = str3;
        pBool2.value = e3Var.f166415v;
        if (str3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "username is null, can't start voip", null);
            return null;
        }
        if (pBool.value || e3Var.f166394a.p()) {
            ((or2.e) bv4.n0.c(or2.e.class)).U8(str);
            yc4.a aVar2 = this.f166575b;
            if (aVar2 == null) {
                throw new IllegalStateException("setMgr() should be called in createVoIPMgr()");
            }
            aVar2.d0(context, pString.value, pBool.value, pBool2.value, pLong.value);
            this.f166577d = true;
            return this.f166575b;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "is out call, but kenerl is not working", null);
        String str4 = pString.value;
        if (pBool2.value) {
            int i16 = i8.f183483g2;
            str2 = "voip_content_video";
        } else {
            int i17 = i8.f183483g2;
            str2 = "voip_content_voice";
        }
        boolean z16 = pBool.value;
        c2.d(str4, str2, z16 ? 1 : 0, 4, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka2));
        return null;
    }

    public boolean u() {
        if (((PowerManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power")) == null) {
            return true;
        }
        return !r0.isInteractive();
    }

    public boolean v() {
        KeyguardManager keyguardManager = (KeyguardManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("keyguard");
        if (keyguardManager == null) {
            return true;
        }
        return keyguardManager.inKeyguardRestrictedInputMode();
    }

    public boolean w() {
        g1 g1Var;
        e3 e3Var = this.f166574a;
        if (e3Var == null || (g1Var = e3Var.f166394a) == null) {
            return false;
        }
        return g1Var.X;
    }

    public boolean x() {
        nd4.z zVar = this.D;
        if (zVar == null) {
            return true;
        }
        nd4.m0 m0Var = (nd4.m0) zVar;
        return !(m0Var.C || !m0Var.A);
    }

    public final Bitmap y(String str) {
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        Bitmap bitmapB = com.tencent.mm.modelavatar.g.b(str, false, 20, null);
        return bitmapB == null ? ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).Ba(str, 20) : bitmapB;
    }

    public k0 z() {
        long jM = m();
        long jN = n();
        e3 e3Var = this.f166574a;
        return new k0(jM, jN, r5.f166844u, e3Var.f166394a.f166478x.f166808i, e3Var.f166415v, e3Var.f166416w);
    }
}
