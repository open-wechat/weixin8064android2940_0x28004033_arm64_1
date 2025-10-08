package com.tencent.mm.plugin.voip.model;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Size;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.events.WearVoipControllerEvent;
import com.tencent.mm.autogen.mmdata.rpt.VoIPShortcutAnswerReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.VoipButtonStatusStruct;
import com.tencent.mm.feature.performance.p4;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.plugin.appbrand.service.v4;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.plugin.voip.widget.VoipScoreDialog;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.v00;
import gl.d4;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.NoSuchElementException;
import nt0.g9;

/* loaded from: classes13.dex */
public abstract class d0 extends yc4.a implements vd4.i {

    /* renamed from: r1 */
    public static final lf3.g f166319r1 = ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).Fa("NewVoipMgr", null);
    public jt.r0 A;
    public int E;
    public com.tencent.mm.plugin.voip.widget.k I;
    public boolean U;
    public de5.c V;
    public boolean W;
    public final boolean X;
    public final boolean Y;
    public nh.q0 Z;

    /* renamed from: d */
    public final nd4.z f166321d;

    /* renamed from: e */
    public nd4.o0 f166322e;

    /* renamed from: f */
    public vd4.p1 f166323f;

    /* renamed from: g */
    public volatile com.tencent.mm.plugin.voip.ui.f f166324g;

    /* renamed from: l1 */
    public long f166327l1;

    /* renamed from: p */
    public String f166331p;

    /* renamed from: p0 */
    public final BroadcastReceiver f166332p0;

    /* renamed from: p1 */
    public final IListener f166333p1;

    /* renamed from: q */
    public com.tencent.mm.storage.d3 f166334q;

    /* renamed from: q1 */
    public final IListener f166335q1;

    /* renamed from: r */
    public boolean f166336r;

    /* renamed from: s */
    public boolean f166337s;

    /* renamed from: t */
    public int f166338t;

    /* renamed from: u */
    public long f166339u;

    /* renamed from: v */
    public long f166340v;

    /* renamed from: x0 */
    public final IListener f166343x0;

    /* renamed from: y0 */
    public boolean f166345y0;

    /* renamed from: h */
    public NewVoipMgr$CleanRunnable f166325h = null;

    /* renamed from: i */
    public boolean f166326i = true;

    /* renamed from: m */
    public boolean f166328m = false;

    /* renamed from: n */
    public boolean f166329n = false;

    /* renamed from: o */
    public final Object f166330o = new Object();

    /* renamed from: w */
    public boolean f166341w = false;

    /* renamed from: x */
    public int f166342x = 4096;

    /* renamed from: y */
    public boolean f166344y = false;

    /* renamed from: z */
    public boolean f166346z = false;
    public long B = -1;
    public boolean C = false;
    public boolean D = false;
    public int F = 0;
    public long G = -1;
    public boolean H = false;

    /* renamed from: J */
    public boolean f166320J = false;
    public boolean K = false;
    public String L = null;
    public long M = 0;
    public long N = 0;
    public int P = 0;
    public boolean Q = false;
    public boolean R = false;
    public int S = 0;
    public boolean T = false;

    public d0() {
        new q3("getSignalStrength");
        this.U = false;
        this.V = null;
        this.W = ((ArrayList) ((com.tencent.mm.modelsimple.t) ((v4) bv4.n0.c(v4.class))).aa()).contains(6);
        this.X = nd4.b0.e();
        this.Y = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_cancel_fullscreen_notification_when_init_voip_mgr, true);
        this.f166332p0 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                PowerManager powerManager = (PowerManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power");
                boolean zEquals = "android.intent.action.USER_PRESENT".equals(action);
                d0 d0Var = this.f166237a;
                boolean z16 = true;
                if (zEquals && powerManager.isScreenOn()) {
                    vd4.p1 p1Var = d0Var.f166323f;
                    if (p1Var != null) {
                        p1Var.q(false);
                        d0Var.f166323f.f381090d = false;
                        if (!yc4.v.aa().f269430j) {
                            yc4.v.fa().f166574a.o(false);
                        }
                        d0Var.f166323f.l(false);
                    }
                } else if ("android.intent.action.SCREEN_ON".equals(action)) {
                    vd4.p1 p1Var2 = d0Var.f166323f;
                    if (p1Var2 != null) {
                        p1Var2.q(false);
                        d0Var.f166323f.f381090d = false;
                        if (!yc4.v.aa().f269430j) {
                            yc4.v.fa().f166574a.o(false);
                        }
                        d0Var.f166323f.l(false);
                    }
                    ((nd4.m0) d0Var.f166321d).c(true);
                } else {
                    if ("android.intent.action.SCREEN_OFF".equals(action)) {
                        vd4.p1 p1Var3 = d0Var.f166323f;
                        if (p1Var3 != null) {
                            p1Var3.f381090d = true;
                            p1Var3.l(true);
                            d0Var.f166323f.q(true);
                            yc4.v.fa().f166574a.o(true);
                        }
                        if (!d0Var.f166326i) {
                            ((nd4.m0) d0Var.f166321d).c(true);
                        }
                        d0Var.B0();
                    }
                    z16 = false;
                }
                ((rr2.m) d0Var).getClass();
                sr2.b0 b0Var = sr2.b0.f358301d;
                ((rd5.t0) rd5.t0.f344539d).B(new sr2.o(z16));
            }
        };
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f166343x0 = new IListener<VoipCheckIsDeviceUsingEvent>(b0Var) { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$2
            {
                this.__eventId = 1403859438;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = (VoipCheckIsDeviceUsingEvent) iEvent;
                if (voipCheckIsDeviceUsingEvent instanceof VoipCheckIsDeviceUsingEvent) {
                    v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
                    d0 d0Var = this.f166247d;
                    v00Var.f214311a = nd4.n0.g(d0Var.f166322e.f310485a);
                    vd4.p1 p1Var = d0Var.f166323f;
                    boolean z16 = (p1Var == null || p1Var.f381089c == null) ? false : true;
                    v00 v00Var2 = voipCheckIsDeviceUsingEvent.f52284g;
                    v00Var2.f214312b = z16;
                    v00Var2.f214313c = true;
                    v00Var2.f214314d = d0Var.f166331p;
                }
                return false;
            }
        };
        this.f166345y0 = false;
        this.f166327l1 = 0L;
        this.f166333p1 = new IListener<WearVoipControllerEvent>(b0Var) { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$13
            {
                this.__eventId = -1744162705;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                final WearVoipControllerEvent wearVoipControllerEvent = (WearVoipControllerEvent) iEvent;
                if (!(wearVoipControllerEvent instanceof WearVoipControllerEvent)) {
                    return false;
                }
                x3.h(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$13.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i16 = wearVoipControllerEvent.f52325g.f213379a;
                        NewVoipMgr$13 newVoipMgr$13 = NewVoipMgr$13.this;
                        if (i16 == 1) {
                            if (nd4.n0.g(newVoipMgr$13.f166243d.f166322e.f310485a)) {
                                newVoipMgr$13.f166243d.l();
                                return;
                            } else {
                                newVoipMgr$13.f166243d.p();
                                return;
                            }
                        }
                        if (i16 != 2) {
                            if (i16 != 3) {
                                return;
                            }
                            newVoipMgr$13.f166243d.q0();
                        } else if (nd4.n0.g(newVoipMgr$13.f166243d.f166322e.f310485a)) {
                            newVoipMgr$13.f166243d.t();
                        } else {
                            newVoipMgr$13.f166243d.V();
                        }
                    }
                });
                return false;
            }
        };
        this.f166335q1 = new NewVoipMgr$14(this, b0Var);
        x8.i1();
        nd4.z zVar = yc4.v.fa().D;
        this.f166321d = zVar;
        if (zVar == null) {
            nd4.m0 m0Var = new nd4.m0();
            this.f166321d = m0Var;
            yc4.v.fa().D = m0Var;
        }
        this.f166338t = yc4.v.fa().m();
        this.f166339u = yc4.v.fa().n();
        this.f166340v = yc4.v.fa().o();
        jd4.q.f279496a.a(Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), this.f166331p, Boolean.valueOf(this.f166336r));
        nd4.z zVar2 = this.f166321d;
        Integer numValueOf = Integer.valueOf(yc4.v.fa().m());
        Long lValueOf = Long.valueOf(yc4.v.fa().n());
        jd4.t tVar = ((nd4.m0) zVar2).f310478z;
        if (tVar != null && numValueOf != null) {
            tVar.f279536g = numValueOf.intValue();
            if (lValueOf != null) {
                tVar.f279537h = lValueOf.longValue();
            }
        }
        vd4.p1 p1Var = yc4.v.fa().E;
        this.f166323f = p1Var;
        if (p1Var != null) {
            p1Var.f381105s = this;
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void A(boolean z16) {
        vd4.x1 x1Var;
        vd4.n0 n0Var;
        gd4.b bVar;
        vd4.p1 p1Var = this.f166323f;
        if (p1Var == null || (x1Var = p1Var.f381093g) == null || (n0Var = x1Var.f381149d) == null || (bVar = n0Var.f381058v) == null) {
            return;
        }
        jd4.j jVar = id4.c.f269444d;
        if (jVar != null) {
            if (jVar.G == 0) {
                boolean z17 = x8.f182599a;
                jVar.G = System.currentTimeMillis();
            }
            long j16 = jVar.G;
            boolean z18 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j16;
            if (201 <= jCurrentTimeMillis && jCurrentTimeMillis < 500) {
                jVar.B++;
                jVar.E += jCurrentTimeMillis;
            } else if (jCurrentTimeMillis > 500) {
                jVar.C++;
                jVar.F += jCurrentTimeMillis;
            }
            jVar.D++;
            jVar.G = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        bVar.f237607a = jCurrentTimeMillis2;
        if (bVar.f237608b) {
            bVar.f237608b = false;
            jd4.j jVar2 = id4.c.f269444d;
            if (jVar2 != null) {
                boolean z19 = x8.f182599a;
                jVar2.o(false, System.currentTimeMillis() - jCurrentTimeMillis2);
            }
        }
    }

    public final boolean A0() {
        if (!this.f166322e.b(4101)) {
            return false;
        }
        this.f166337s = false;
        com.tencent.mm.plugin.voip.widget.k kVar = this.I;
        if (kVar != null) {
            kVar.f167124n = false;
        }
        C0(4101);
        int i16 = this.f166322e.f310485a;
        if (261 == i16 || 7 == i16) {
            yc4.v.fa().O(1, true);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(11046, 2, Long.valueOf(yc4.v.fa().n()), Integer.valueOf(yc4.v.fa().m()), 0, Integer.valueOf(this.f166336r ? 1 : 0));
            g0Var.c(11080, 2, 0, 0);
        } else if (1 == i16 || 3 == i16) {
            yc4.v.fa().O(1, true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11046, 1, Long.valueOf(yc4.v.fa().n()), Integer.valueOf(yc4.v.fa().m()), 0, Integer.valueOf(this.f166336r ? 1 : 0));
        }
        yc4.v.fa().f166574a.f166394a.t();
        yc4.v.fa().f166574a.f166394a.s();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void B(int i16) {
        vd4.n0 n0Var;
        vd4.r1 r1Var;
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPRenderMgr", "setHWDecMode, hwdec: %d, before changeSurfaceRender :%d", Integer.valueOf(i16), 0);
            vd4.x1 x1Var = p1Var.f381093g;
            if (x1Var != null && (n0Var = x1Var.f381149d) != null && (r1Var = n0Var.f381071l) != null) {
                r1Var.E(0);
            }
            p1Var.f381101o.f279445a.a(26);
        }
    }

    public void B0() {
        nd4.z zVar = this.f166321d;
        if (zVar != null) {
            ((nd4.m0) zVar).C = false;
            ((nd4.m0) zVar).getClass();
            fd4.e.f227951a.a();
        }
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "close");
        bundle.putLong("roomKey", yc4.v.fa().f166574a.f());
        bundle.putBoolean("isVideoCall", this.f166337s);
        bundle.putBoolean("isOutCall", this.f166336r);
        bundle.putString(d4.COL_USERNAME, this.f166331p);
        ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.VOIP, bundle);
        if (zVar != null) {
            ((nd4.m0) zVar).C = false;
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void C(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "steve:[simucall]onNewSimulCallAutoAccept, callType: " + i16, null);
        if (this.f166322e.b(4100)) {
            yc4.v.fa().a(i16 == 1, i16 == 1);
            B0();
            if (i16 == 1 && nd4.n0.g(this.f166322e.f310485a)) {
                C0(4101);
            }
            C0(4100);
        }
    }

    public abstract void C0(int i16);

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void D(int i16) {
        vd4.n0 n0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "setSharpenFilter1080p, isON: " + i16 + "\uff0cmVoipUI: " + this.f166324g, null);
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            p1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPRenderMgr", "setSharpenFilter1080p, mIsStarted:%b, isON:%d", Boolean.TRUE, Integer.valueOf(i16));
            vd4.x1 x1Var = p1Var.f381093g;
            if (x1Var == null || (n0Var = x1Var.f381149d) == null) {
                return;
            }
            n0Var.d(new vd4.m0(n0Var, i16));
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void E() {
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            p1Var.f381101o.getClass();
            jd4.d dVar = id4.c.f269445e;
            if (dVar != null) {
                int i16 = yc4.v.aa().f269439s;
                int[] iArr = dVar.f279386g;
                if (i16 > ph5.z.I(iArr)) {
                    iArr[0] = i16;
                }
                int iZ = ph5.z.Z(iArr);
                if (i16 != 0 && (i16 < iZ || iZ == 0)) {
                    iArr[1] = i16;
                }
                int i17 = dVar.f279384e + i16;
                dVar.f279384e = i17;
                dVar.f279384e = i17 / 2;
                if (Math.abs(dVar.f279385f - i16) > 50) {
                    if (dVar.f279385f > i16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPEncoderReport", "encode bitrate down ", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPEncoderReport", "encode bitrate up ", null);
                    }
                }
                dVar.f279385f = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPEncoderReport", "encode bitrate refresh ,current is " + dVar.f279385f + ' ', null);
            }
            jd4.d dVar2 = id4.c.f269445e;
            if (dVar2 != null) {
                long j16 = yc4.v.aa().f269440t;
                long[] jArr = dVar2.f279387h;
                kotlin.jvm.internal.o.g(jArr, "<this>");
                if (jArr.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                if (j16 > jArr[0]) {
                    jArr[0] = j16;
                }
                if (jArr.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                long j17 = jArr[jArr.length - 1];
                if (j16 != 0 && (j16 < j17 || j17 == 0)) {
                    jArr[1] = j16;
                }
                long j18 = dVar2.f279389j + j16;
                dVar2.f279389j = j18;
                dVar2.f279389j = j18 / 2;
                if (Math.abs(dVar2.f279388i - j16) > 50) {
                    if (dVar2.f279388i > j16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPEncoderReport", "encode frameRate down ", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPEncoderReport", "encode frameRate up ", null);
                    }
                }
                dVar2.f279388i = j16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPEncoderReport", "encode frameRate refresh ,current is " + dVar2.f279388i + ' ', null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0129  */
    @Override // com.tencent.mm.plugin.voip.model.l3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(int r10, java.lang.String r11, final int r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.d0.F(int, java.lang.String, int, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void G(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onSessionBeingCalled, callType: " + i16, null);
        if (this.f166322e.b(4110)) {
            yc4.v.fa().a(i16 == 1, i16 == 1);
            B0();
            if (i16 == 1 && nd4.n0.g(this.f166322e.f310485a)) {
                C0(4101);
            }
            C0(4110);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public long H() {
        long j16 = ((nd4.m0) this.f166321d).f310461i;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.NewVoipMgr", "totalDeviceNearTime: %s", Long.valueOf(j16));
        return j16 / 1000;
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void J(int i16, int i17, int i18, byte[] bArr) {
        vd4.x1 x1Var;
        vd4.n0 n0Var;
        if (this.f166323f != null) {
            if (this.f166324g != null && this.f166345y0 && !yc4.v.fa().w()) {
                this.f166324g.z(false);
                this.f166323f.getClass();
            }
            this.f166345y0 = yc4.v.fa().w();
            vd4.p1 p1Var = this.f166323f;
            if (p1Var == null || (x1Var = p1Var.f381093g) == null || bArr == null || (n0Var = x1Var.f381149d) == null) {
                return;
            }
            n0Var.d(new vd4.h0(n0Var, i16, i17, bArr));
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void K() {
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onNoResp", null);
        C0(4105);
        String strH1 = this.f166334q.h1();
        if (this.f166337s) {
            int i16 = i8.f183483g2;
            str = "voip_content_video";
        } else {
            int i17 = i8.f183483g2;
            str = "voip_content_voice";
        }
        boolean z16 = this.f166336r;
        c2.d(strH1, str, z16 ? 1 : 0, 4, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(z16 ? R.string.kah : R.string.kad));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 6, Integer.valueOf(w4.m(p0())));
        k0();
        int i18 = this.f166338t;
        long j16 = this.f166339u;
        long j17 = this.f166340v;
        boolean zA = fd4.f.f227957a.a();
        boolean z17 = this.f166336r;
        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
        voIPShortcutAnswerReportStruct.f58752d = i18;
        voIPShortcutAnswerReportStruct.f58753e = j16;
        voIPShortcutAnswerReportStruct.f58754f = (int) j17;
        voIPShortcutAnswerReportStruct.f58755g = zA ? 1 : 0;
        voIPShortcutAnswerReportStruct.f58757i = z17 ? 4 : 3;
        voIPShortcutAnswerReportStruct.o();
        voIPShortcutAnswerReportStruct.k();
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void L(int i16) {
        z0(i16 != 2 ? i16 != 3 ? i16 != 4 ? new jt.r0(i16, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6p), 3) : new jt.r0(i16, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6m), 3) : new jt.r0(i16, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6o), 3) : new jt.r0(i16, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6n), 3));
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void M(int i16) {
        vd4.n0 n0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "setSharpenFilter, isON: " + i16 + "\uff0cmVoipUI: " + this.f166324g, null);
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            p1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPRenderMgr", "setSharpenFilter, mIsStarted:%b, isON:%d", Boolean.TRUE, Integer.valueOf(i16));
            vd4.x1 x1Var = p1Var.f381093g;
            if (x1Var == null || (n0Var = x1Var.f381149d) == null) {
                return;
            }
            n0Var.d(new vd4.l0(n0Var, i16));
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void N(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "remote voip mode changed, cmd:%d", Integer.valueOf(i16));
        if (i16 == 1 || i16 == 3 || i16 == 5 || i16 == 6 || i16 == 7) {
            if (this.f166337s) {
                C0(4101);
                yc4.v.fa().f166574a.f166394a.t();
                yc4.v.fa().f166574a.f166394a.s();
                return;
            }
            return;
        }
        if (i16 == 101) {
            C0(4113);
        } else {
            if (i16 != 102) {
                return;
            }
            C0(4112);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void O() {
        vd4.x1 x1Var;
        vd4.c0 c0Var;
        vd4.p1 p1Var = this.f166323f;
        if (p1Var == null || (x1Var = p1Var.f381093g) == null || (c0Var = x1Var.f381147b) == null) {
            return;
        }
        c0Var.b(new vd4.v1(x1Var));
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void P(int i16, int i17) {
        vd4.x1 x1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "adjustHWViewAspectRatio, HWDecsize:%dx%d", Integer.valueOf(i16), Integer.valueOf(i17));
        vd4.p1 p1Var = this.f166323f;
        if (p1Var == null || i16 == 0 || i17 == 0) {
            return;
        }
        if (p1Var.f381094h) {
            if (!p1Var.f381100n || (x1Var = p1Var.f381093g) == null) {
                return;
            }
            Size size = new Size(i17, i16);
            vd4.n0 n0Var = x1Var.f381149d;
            if (n0Var != null) {
                n0Var.l(size);
                return;
            }
            return;
        }
        vd4.x1 x1Var2 = p1Var.f381093g;
        if (x1Var2 != null) {
            p1Var.f381094h = true;
            Size size2 = new Size(i17, i16);
            vd4.n0 n0Var2 = x1Var2.f381149d;
            if (n0Var2 != null) {
                n0Var2.l(size2);
            }
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void Q() {
        if (this.D || this.f166324g == null || this.f166324g.J4() == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.d0$$a
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.ui.widget.dialog.g0 g0VarX;
                final d0 d0Var = this.f166347d;
                d0Var.getClass();
                try {
                    g0VarX = tw4.e1.x(d0Var.f166324g.J4(), d0Var.f166324g.J4().getString(R.string.kc5), null, d0Var.f166324g.J4().getString(R.string.vi), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.d0$$i
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i16) {
                            d0Var.r0(4103);
                            yc4.v.fa().k();
                            dialogInterface.dismiss();
                        }
                    });
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.NewVoipMgr", e16, "failed to show alert", new Object[0]);
                    g0VarX = null;
                }
                if (g0VarX == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.NewVoipMgr", "new dialog failed", null);
                    return;
                }
                g0VarX.setCancelable(false);
                g0VarX.setCanceledOnTouchOutside(false);
                g0VarX.show();
                d0Var.D = true;
            }
        });
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void R() {
        jt.r0 r0Var;
        jt.r0 r0Var2;
        boolean z16 = this.K;
        boolean z17 = this.f166337s;
        nd4.m0 m0Var = (nd4.m0) this.f166321d;
        m0Var.getClass();
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.e0.f263793c, m0Var.f310466n);
        m0Var.f310467o = j0VarIg;
        if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIP.VoIPAudioManager", "requestAudioFocus: gain focus", null);
            m0Var.k(false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIP.VoIPAudioManager", "requestAudioFocus: not gain focus", null);
            m0Var.k(true);
        }
        if (tl3.f0.i()) {
            bv4.m mVarC = bv4.n0.c(jt.s0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            jt.s0.kg((jt.s0) mVarC, 3, null, 2, null);
        }
        m0Var.f310476x = z17;
        boolean zH = tl3.f0.h();
        mf1.p pVar = m0Var.f310473u;
        if (zH && (r0Var2 = m0Var.f310471s) != null) {
            pVar.c(r0Var2.f284104a, true);
            return;
        }
        if (!tl3.f0.h() && (r0Var = m0Var.f310472t) != null) {
            pVar.c(r0Var.f284104a, true);
            return;
        }
        if (((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ba()) {
            pVar.c(4, false);
            return;
        }
        if (((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ia()) {
            pVar.c(3, false);
            return;
        }
        if (z16 && !m0Var.f310468p) {
            pVar.c(2, false);
            return;
        }
        if (z17) {
            pVar.c(1, false);
        } else if (tl3.f0.h()) {
            jt.r0 r0Var3 = m0Var.f310471s;
            pVar.c(r0Var3 != null ? r0Var3.f284104a : 2, false);
        } else {
            jt.r0 r0Var4 = m0Var.f310472t;
            pVar.c(r0Var4 != null ? r0Var4.f284104a : 2, false);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void T() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "on accept", null);
        B0();
        C0(4100);
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean U(boolean z16) {
        if (!i0(z16)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.Voip.NewVoipMgr", "miniOnlyHidenVoip: %b", Boolean.valueOf(z16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onMinimizeVoip, async to minimize", null);
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        com.tencent.mm.plugin.voip.widget.k kVar = this.I;
        if (kVar != null) {
            kVar.M4(false);
            this.I = null;
        }
        rr2.m mVar = (rr2.m) this;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterVoipMgr", "do minimizeVoip", null);
        int i16 = mVar.f166322e.f310485a;
        if (262 == i16 || 8 == i16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterVoipMgr", "voip call has finished!\uff0cstate is %s", Integer.valueOf(i16));
        } else {
            if (mVar.f166324g != null) {
                mVar.f166324g.setScreenEnable(true);
            }
            mVar.m0(14);
            mVar.E = 2;
            mVar.F++;
            mVar.I = new com.tencent.mm.plugin.voip.widget.k(mVar, mVar.f166322e.f310485a, mVar.f166334q, mVar.f166337s, mVar.f166336r, z16);
            int i17 = mVar.f166322e.f310485a;
            if ((260 == i17 || 6 == i17) && 1 != rg0.j1.u().d().q(327948, 0)) {
                rg0.j1.u().d().z(327948, 1);
            }
            int i18 = mVar.f166322e.f310485a;
            if (256 == i18 || 257 == i18) {
                mVar.B0();
            }
            i2 i2VarFa = yc4.v.fa();
            i2VarFa.f166589p = true;
            i2VarFa.f166590q = z16;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean V() {
        int i16 = this.f166338t;
        long j16 = this.f166339u;
        long j17 = this.f166340v;
        boolean zA = fd4.f.f227957a.a();
        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
        voIPShortcutAnswerReportStruct.f58752d = i16;
        voIPShortcutAnswerReportStruct.f58753e = j16;
        voIPShortcutAnswerReportStruct.f58754f = (int) j17;
        voIPShortcutAnswerReportStruct.f58755g = zA ? 1 : 0;
        voIPShortcutAnswerReportStruct.f58756h = 0;
        voIPShortcutAnswerReportStruct.f58757i = 2;
        voIPShortcutAnswerReportStruct.o();
        voIPShortcutAnswerReportStruct.k();
        return w0(false);
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void W() {
        m0(13);
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void Y(boolean z16, boolean z17, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.H || Build.VERSION.SDK_INT < 29 || com.tencent.mm.app.x.INSTANCE.f51246n) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "start channel ring, now:" + jCurrentTimeMillis, null);
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onResumeGoodNetStatus", null);
        if (this.f166324g != null) {
            this.f166324g.R2();
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void a0() {
        String string;
        String str;
        if (nd4.n0.h(this.f166322e.f310485a)) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kab, o0(x8.H1(this.B)));
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(this.f166336r ? R.string.ka3 : R.string.kad);
        }
        String str2 = string;
        String strH1 = this.f166334q.h1();
        if (this.f166337s) {
            int i16 = i8.f183483g2;
            str = "voip_content_video";
        } else {
            int i17 = i8.f183483g2;
            str = "voip_content_voice";
        }
        c2.f(strH1, str, this.f166336r ? 1 : 0, 6, str2, false, new di5.l() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$6
            @Override // di5.l
            public Object invoke(Object obj) {
                this.f166251d.t0(4);
                return null;
            }
        });
        if (this.f166336r && !nd4.n0.h(this.f166322e.f310485a)) {
            yc4.v.fa().c();
        }
        yc4.v.fa().s(7);
        k0();
        this.R = true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void b(com.tencent.mm.plugin.voip.ui.f fVar) {
        this.F++;
        if (this.f166324g != null) {
            this.f166324g = null;
            ((nd4.m0) this.f166321d).i(this.f166324g);
        }
        v0(fVar, 2);
        int i16 = this.f166322e.f310485a;
        if (261 != i16) {
        }
        jt.r0 r0Var = this.A;
        if (r0Var != null) {
            int i17 = r0Var.f284104a;
        }
        if (256 == i16 && 257 == i16) {
            B0();
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void b0() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11522, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), Integer.valueOf(!this.f166336r ? 1 : 0), 1);
        nd4.d0.j(yc4.v.fa().m(), yc4.v.fa().n(), !this.f166336r ? 1 : 0, 3);
        ((hv4.k) ((ha0.e) bv4.n0.c(ha0.e.class))).getClass();
        hv4.k.f265359n = 0;
        int[] iArr = hv4.k.f265355g;
        iArr[0] = 0;
        iArr[1] = 0;
        hv4.k.f265360o = 0;
        hv4.k.f265358m.post(new hv4.j());
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void c() {
        boolean z16 = this.f166336r;
        nd4.z zVar = this.f166321d;
        if (!z16 || !nd4.n0.f(i()) || !yc4.v.fa().x()) {
            if (nd4.n0.e(i()) && yc4.v.fa().x()) {
                this.W = ((ArrayList) ((com.tencent.mm.modelsimple.t) ((v4) bv4.n0.c(v4.class))).aa()).contains(6);
                boolean zBa = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ba();
                if (!this.W && this.X && zBa) {
                    return;
                }
                ((nd4.m0) zVar).e(this.f166331p, this.f166337s, this.f166336r);
                return;
            }
            return;
        }
        ((nd4.m0) zVar).e(this.f166331p, this.f166337s, this.f166336r);
        if (this.f166336r) {
            nd4.m0 m0Var = (nd4.m0) zVar;
            m0Var.getClass();
            if ((((ArrayList) ((com.tencent.mm.modelsimple.t) ((v4) bv4.n0.c(v4.class))).aa()).contains(6) || !m0Var.f310469q) && !m0Var.f310475w) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIP.VoIPAudioManager", "car online not allow to start bt", null);
                return;
            }
            int i16 = (m0Var.f310476x || !m0Var.f310475w) ? 1 : 2;
            mf1.p pVar = m0Var.f310473u;
            pVar.getClass();
            pVar.c(((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).sa(i16).f284104a, false);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void c0(int i16, int i17, int i18, ByteBuffer byteBuffer) {
        vd4.x1 x1Var;
        vd4.n0 n0Var;
        if (this.f166323f != null) {
            if (this.f166324g != null && !yc4.v.fa().w()) {
                this.f166324g.z(false);
            }
            vd4.p1 p1Var = this.f166323f;
            if (p1Var == null || (x1Var = p1Var.f381093g) == null || byteBuffer == null || (n0Var = x1Var.f381149d) == null) {
                return;
            }
            n0Var.d(new vd4.i0(n0Var, i16, i17, byteBuffer));
        }
    }

    @Override // pd4.d
    public void d(int i16) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:263:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02ba  */
    @Override // yc4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(final android.content.Context r17, java.lang.String r18, boolean r19, boolean r20, long r21) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.d0.d0(android.content.Context, java.lang.String, boolean, boolean, long):void");
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void e() {
        com.tencent.mm.plugin.voip.widget.k kVar = this.I;
        if (kVar != null) {
            kVar.M4(false);
            this.I = null;
        }
        i2 i2VarFa = yc4.v.fa();
        i2VarFa.f166589p = false;
        i2VarFa.f166590q = false;
    }

    public final boolean e0() {
        if (!this.f166322e.b(4100)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onAcceptVoiceInvite", null);
        B0();
        yc4.v.fa().a(true, this.f166337s);
        C0(4111);
        C0(4100);
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onNetWorkCostMax", null);
        if (this.f166324g != null) {
            this.f166324g.f();
        }
    }

    public final boolean f0() {
        if (!nd4.n0.h(this.f166322e.f310485a)) {
            return false;
        }
        SharedPreferences sharedPreferences = p0().getSharedPreferences("voip_plugin_prefs", 0);
        if (sharedPreferences.getBoolean("voip_shortcut_has_added", false)) {
            return false;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VOIPShortcutAutoadd");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "voip shortcut autoAdd is %s", strD);
        if (strD == null || !strD.equals("0") || x8.H1(this.B) <= 30) {
            if (strD == null || !strD.equals("1") || x8.H1(this.B) <= 15) {
                return false;
            }
            l0(sharedPreferences);
            return false;
        }
        int i16 = sharedPreferences.getInt("voip_shortcut_prompt_times", 0);
        boolean z16 = sharedPreferences.getBoolean("voip_shortcut_never_show_anymore", false);
        if (i16 >= 3 || z16) {
            return false;
        }
        Context contextP0 = p0();
        View viewInflate = View.inflate(contextP0, R.layout.bxs, null);
        final CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.jld);
        checkBox.setChecked(false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.jlf);
        if (1 == x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VOIPCallType"), 0)) {
            textView.setText(R.string.k_v);
        } else {
            textView.setText(R.string.k_w);
        }
        tw4.e1.H(contextP0, false, contextP0.getString(R.string.yv), viewInflate, contextP0.getString(R.string.zu), contextP0.getString(R.string.wx), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i17) {
                this.f166238d.l0(this.f166238d.p0().getSharedPreferences("voip_plugin_prefs", 0));
                d0 d0Var = this.f166238d;
                int i18 = d0Var.f166342x;
                if (4096 != i18) {
                    d0Var.C0(i18);
                    this.f166238d.f166342x = 4096;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NewVoipMgr$10.this.f166238d.n0();
                    }
                });
            }
        }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$11
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i17) {
                if (checkBox != null) {
                    this.f166241e.p0().getSharedPreferences("voip_plugin_prefs", 0).edit().putBoolean("voip_shortcut_never_show_anymore", checkBox.isChecked()).commit();
                }
                d0 d0Var = this.f166241e;
                int i18 = d0Var.f166342x;
                if (4096 != i18) {
                    d0Var.C0(i18);
                    this.f166241e.f166342x = 4096;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NewVoipMgr$11.this.f166241e.n0();
                    }
                });
            }
        });
        sharedPreferences.edit().putInt("voip_shortcut_prompt_times", i16 + 1).commit();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void g(VoIPRenderTextureView voIPRenderTextureView) {
    }

    public void g0(int i16) {
        boolean z16 = this.f166337s;
        boolean z17 = !yc4.v.aa().f269430j;
        nd4.m0 m0Var = (nd4.m0) this.f166321d;
        boolean z18 = !m0Var.f310477y;
        boolean zB = m0Var.b();
        sd4.c cVar = sd4.c.f354941a;
        boolean z19 = sd4.c.f354942b != null;
        boolean z26 = 1 != this.E;
        yc4.v.aa().getClass();
        kd4.a aVar = new kd4.a(z16, z18, zB, z17, z19, false, z26);
        int i17 = this.f166338t;
        long j16 = this.f166339u;
        long j17 = this.f166340v;
        boolean z27 = this.f166336r;
        long j18 = i16;
        m0Var.f310473u.getClass();
        String strC = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).fa().c();
        VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
        voipButtonStatusStruct.f58780d = i17;
        voipButtonStatusStruct.f58781e = j16;
        voipButtonStatusStruct.f58782f = j17 == 0 ? 1L : 2L;
        voipButtonStatusStruct.f58783g = z27 ? 1L : 2L;
        voipButtonStatusStruct.p(aVar.toString());
        voipButtonStatusStruct.f58786j = j18;
        voipButtonStatusStruct.f58785i = System.currentTimeMillis();
        voipButtonStatusStruct.q(strC);
        voipButtonStatusStruct.k();
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void h(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onBadNetStatus", null);
        if (this.f166324g != null) {
            this.f166324g.J2(z16);
        }
        if (!nd4.n0.g(this.f166322e.f310485a) && !((nd4.m0) this.f166321d).b()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f166327l1 > 30000) {
                this.f166327l1 = jCurrentTimeMillis;
                Bundle bundle = new Bundle();
                bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "bad_net");
                ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.VOIP, bundle);
            }
        }
        StringBuilder sb6 = new StringBuilder("report the bad net toast room key is ");
        sb6.append(yc4.v.fa().n());
        sb6.append("and in the side");
        sb6.append(z16 ? 1 : 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", sb6.toString(), null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(yc4.v.fa().n());
        objArr[1] = Integer.valueOf(z16 ? 1 : 2);
        g0Var.q(17151, true, true, objArr);
    }

    public final boolean h0(boolean z16) {
        if (!this.f166322e.b(4098)) {
            return false;
        }
        r0(4098);
        yc4.v.fa().k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", z16 ? "onCancelVideoInvite" : "onCancelVoiceInvite", null);
        return true;
    }

    @Override // yc4.a
    public int i() {
        nd4.o0 o0Var = this.f166322e;
        if (o0Var == null) {
            return -1;
        }
        return o0Var.f310485a;
    }

    public boolean i0(boolean z16) {
        if (yc4.v.fa().f166589p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "current state is mini, cannot mini!", null);
            return false;
        }
        if (!this.f166320J || z16) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "has phone call  cannot mini!", null);
        return false;
    }

    @Override // yc4.a
    public vd4.p1 j() {
        return this.f166323f;
    }

    public final void j0() {
        synchronized (this.f166330o) {
            jd4.q qVar = jd4.q.f279496a;
            long j16 = this.B;
            qVar.b(j16 == -1 ? 0L : x8.H1(j16), this.f166337s ? 1L : 0L);
            jd4.u.f279538a.a();
            vd4.p1 p1Var = this.f166323f;
            if (p1Var != null) {
                p1Var.n();
            }
            yc4.v.aa().d();
            nd4.m0 m0Var = (nd4.m0) this.f166321d;
            m0Var.n();
            q3 q3Var = m0Var.f310453a;
            if (q3Var != null) {
                q3Var.quitSafely();
            }
            m0Var.f310453a = null;
            nd4.m0 m0Var2 = (nd4.m0) this.f166321d;
            boolean z16 = m0Var2.f310462j;
            mf1.p pVar = m0Var2.f310473u;
            if (z16) {
                pVar.getClass();
                jk.a aVar = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).f280454g;
                if (aVar != null) {
                    aVar.b();
                }
            } else if (m0Var2.b()) {
                pVar.getClass();
                jk.a aVar2 = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).f280454g;
                if (aVar2 != null) {
                    aVar2.b();
                }
            }
            pVar.b();
            ho4.j0 j0Var = m0Var2.f310467o;
            if (j0Var != null) {
                ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
            }
            m0Var2.f310467o = null;
            m0Var2.j();
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void k(VoIPRenderTextureView view, int i16) {
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            p1Var.getClass();
            kotlin.jvm.internal.o.g(view, "view");
            view.setSurfaceTextureListener(new vd4.t0(new kotlin.jvm.internal.h0(), new kotlin.jvm.internal.h0(), p1Var, i16));
        }
    }

    public void k0() {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                d0 d0Var = this.f166254d;
                d0Var.L = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "it is uninit voip report", null);
                if (!d0Var.T) {
                    hv4.k kVar = (hv4.k) ((ha0.e) bv4.n0.c(ha0.e.class));
                    kVar.getClass();
                    q3 q3Var = hv4.k.f265358m;
                    q3Var.removeCallbacksAndMessages(null);
                    q3Var.quit();
                    if (hv4.k.f265360o == 0) {
                        kVar.aa(hv4.k.f265356h);
                    }
                    if ((hv4.k.f265360o != 0) != false) {
                        d0Var.T = true;
                        ((hv4.k) ((ha0.e) bv4.n0.c(ha0.e.class))).getClass();
                        int i16 = eo.h.a(31) ? hv4.k.f265356h : hv4.k.f265357i;
                        ((hv4.k) ((ha0.e) bv4.n0.c(ha0.e.class))).getClass();
                        int i17 = hv4.k.f265359n / hv4.k.f265360o;
                        int i18 = !d0Var.f166336r ? 1 : 0;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipHelper", "before convert, beforeNetType:%s, afterNetType:%s", Integer.valueOf(i16), 0);
                        int i19 = i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 6 ? i16 : 6 : 3 : 5 : 2 : 4;
                        if (i16 == 2) {
                            i16 = 4;
                        } else if (i16 == 3) {
                            i16 = 2;
                        } else if (i16 == 4) {
                            i16 = 5;
                        } else if (i16 == 5) {
                            i16 = 3;
                        } else if (i16 == 6) {
                            i16 = 6;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipHelper", "after convert, beforeNetType:%s, afterNetType:%s", Integer.valueOf(i19), 0);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(16519, true, true, Long.valueOf(yc4.v.fa().o()), Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Integer.valueOf(i18), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i19), Integer.valueOf(i16), 0, 0, Integer.valueOf(i17));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipHelper", "reportVoipNetChangeCost is memberIdx =" + i18 + "|switchNetworkTimestamp " + jCurrentTimeMillis + "|beforeNetType " + i19 + "|afterNetType" + i16 + "|beforeNetStrength0|afterNetStrength0|avgNetStrength" + i17, null);
                    }
                }
                d0Var.n0();
            }
        });
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean l() {
        nd4.o0 o0Var = this.f166322e;
        if (o0Var == null || !o0Var.b(4100)) {
            return false;
        }
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            p1Var.getClass();
            hd4.c cVarL = yc4.v.fa().l("CAMERA");
            if (cVarL != null) {
                cVarL.b(new vd4.i1(p1Var));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onAcceptVideoInvite", null);
        B0();
        yc4.v.fa().a(false, this.f166337s);
        C0(4100);
        return true;
    }

    public final void l0(SharedPreferences sharedPreferences) {
        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
        intent.putExtra("duplicate", false);
        Intent intent2 = new Intent("com.tencent.mm.action.BIZSHORTCUT");
        intent2.addFlags(67108864);
        if (1 == x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VOIPCallType"), 0)) {
            intent2.putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_voip");
            intent.putExtra("android.intent.extra.shortcut.NAME", p0().getString(R.string.um));
            intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(p0(), R.drawable.bfo));
            intent.putExtra("shortcut_icon_resource_id", R.drawable.bfo);
        } else {
            intent2.putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_voip_audio");
            intent.putExtra("android.intent.extra.shortcut.NAME", p0().getString(R.string.uo));
            intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(p0(), R.drawable.bfp));
            intent.putExtra("shortcut_icon_resource_id", R.drawable.bfp);
        }
        intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
        m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
        Context contextP0 = p0();
        ((l90.e) hVar).getClass();
        qi1.c.a(contextP0, intent, null, null, false);
        sharedPreferences.edit().putBoolean("voip_shortcut_has_added", true).commit();
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void m(boolean z16, boolean z17) {
    }

    public void m0(int i16) {
        if (this.f166346z) {
            int i17 = yc4.v.aa().f269438r == 0 ? 2 : 4;
            long j16 = this.f166338t;
            long j17 = this.f166339u;
            long j18 = this.f166340v;
            boolean z16 = this.f166336r;
            long j19 = i17;
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(i16));
            voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q("");
            voipButtonStatusStruct.k();
        }
    }

    @Override // yc4.a
    public void n(boolean z16, boolean z17) {
        int iC = nd4.n0.c(z16, z17);
        if (this.f166341w) {
            if (iC == 0) {
                iC = 1;
            } else if (256 == iC) {
                iC = CdnLogic.kAppTypeFestivalImage;
            }
        }
        if (z16) {
            this.f166322e = nd4.n0.b(iC);
        } else {
            this.f166322e = nd4.n0.a(iC);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "steve:[simucall] resetStateMachine, initState:%d,isOutCall:%s,isVideoCall:%s", Integer.valueOf(iC), Boolean.valueOf(z16), Boolean.valueOf(z17));
        this.f166336r = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.tencent.mm.plugin.voip.model.NewVoipMgr$CleanRunnable] */
    public void n0() {
        String str;
        boolean z16;
        int i16;
        nh.q0 q0Var = this.Z;
        if (q0Var != null) {
            q0Var.a();
            this.Z = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "finish", null);
        nl.i0 i0Var = nl.i0.f312554a;
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.proc.VoipTracker", "#markVoipFinish: " + this.f166339u, null);
        i0Var.a();
        lf3.g gVar = f166319r1;
        if (gVar != null) {
            ((p4) gVar).a(Long.valueOf(this.f166339u));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "finish: isStartVoip=" + this.H, null);
        de5.c cVar = this.V;
        if (cVar != null) {
            cVar.cancel(false);
            this.V = null;
        }
        g0(5);
        this.f166346z = false;
        this.H = false;
        this.f166320J = false;
        boolean z17 = jd4.q.f279509n;
        int i17 = this.F;
        if (i17 != -1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11700, Integer.valueOf(i17), Long.valueOf(x8.H1(this.B)));
            this.F = -1;
        }
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.f166332p0);
        } catch (Exception unused) {
        }
        ((nd4.m0) this.f166321d).n();
        this.f166343x0.dead();
        this.f166333p1.dead();
        this.f166335q1.dead();
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            p1Var.n();
            this.f166323f = null;
        }
        if (this.f166324g != null) {
            this.f166324g.M4(true);
            this.f166324g = null;
            ((nd4.m0) this.f166321d).i(this.f166324g);
        }
        com.tencent.mm.plugin.voip.widget.k kVar = this.I;
        if (kVar != null) {
            kVar.M4(true);
            this.I = null;
        }
        B0();
        if (yc4.v.fa() != null) {
            yc4.v.fa().r();
            if (this.f166337s) {
                yc4.v.fa().I(false, true, this.f166331p);
            } else {
                yc4.v.fa().I(false, false, this.f166331p);
            }
            yc4.v.fa().f(com.tencent.mm.sdk.platformtools.a3.f181960a, this);
        }
        ((nd4.m0) this.f166321d).f();
        byte b16 = this.B != -1 || this.f166336r;
        i2 i2VarFa = yc4.v.fa();
        i2VarFa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "cleanMgr", null);
        i2VarFa.f166595v = 0L;
        if (i2VarFa.f166575b == null) {
            yc4.v.aa().d();
        }
        i2VarFa.f166576c = false;
        i2VarFa.f166577d = false;
        i2VarFa.f166575b = null;
        i2VarFa.f166588o = false;
        i2VarFa.f166594u = false;
        nd4.z zVar = i2VarFa.D;
        if (zVar != null) {
            ((nd4.m0) zVar).f();
            i2VarFa.D = null;
        }
        vd4.p1 p1Var2 = i2VarFa.E;
        if (p1Var2 != null) {
            p1Var2.n();
            i2VarFa.E = null;
        }
        yc4.v.da().a(true);
        i2 i2VarFa2 = yc4.v.fa();
        v2protocal v2protocal = i2VarFa2.f166574a.f166394a.f166478x;
        kotlin.jvm.internal.o.g(v2protocal, "v2protocal");
        Debug.MemoryInfo memoryInfoB = vi.d.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i18 = v2protocal.S1;
        if (i18 <= 0) {
            int i19 = v2protocal.field_videoDuration;
            i18 = i19 == 0 ? 0 : v2protocal.E1 / i19;
        }
        long j16 = i18;
        long j17 = memoryInfoB.nativePss;
        long j18 = memoryInfoB.dalvikPss;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipBeautyPerfStat", "doPerfIdKeyStat, beautyCmd:0, captureFps:" + j16 + ", nativePss:" + j17 + ", dalvikPss:" + j18 + ", roomId:" + l0.f166661a, null);
        if (j16 > 0 && l0.f166661a > 0 && j17 > 0 && j18 > 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1336L, 0L, j16);
            g0Var.B(1336L, 1L, 1L);
            g0Var.B(1336L, 5L, j18);
            g0Var.B(1336L, 6L, 1L);
            g0Var.B(1336L, 10L, j17);
            g0Var.B(1336L, 11L, 1L);
            g0Var.B(1336L, 30L, 1L);
            g0Var.c(19454, Integer.valueOf(l0.f166661a), 0, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
        }
        l0.f166661a = 0;
        i2VarFa2.f166574a.f166394a.f166478x.S1 = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "resetCaptureFps", null);
        if (this.f166328m) {
            this.f166325h = new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$CleanRunnable
                @Override // java.lang.Runnable
                public void run() {
                    d0 d0Var = this.f166256d;
                    d0Var.j0();
                    d0Var.f166325h = null;
                }
            };
            ((rd5.t0) rd5.t0.f344539d).g(this.f166325h);
        } else {
            j0();
        }
        com.tencent.mm.booter.b.d().b();
        b2.a().e();
        b2.a().b(null);
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(40);
        yc4.v.fa().k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "finish, isFinishFromShutdown: %s", Boolean.valueOf(this.f166329n));
        if (this.f166329n) {
            VoipScoreState voipScoreState = yc4.v.fa().f166574a.f166394a.O;
            voipScoreState.getClass();
            rg0.j1.i();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_VOIP_LAST_SCORE_TIME_LONG;
            long jLongValue = ((Long) r2VarD.m(y2Var, -1L)).longValue();
            voipScoreState.f166262i = jLongValue > 0 ? jLongValue : 0L;
            long jP = g9.p();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipScoreState", "needShowScoreDialog, current:%s, lastShowScoreTime:%s, scoreIntervalDay:%s", Long.valueOf(jP), Long.valueOf(jLongValue), Integer.valueOf(voipScoreState.f166258e));
            if (x8.K0(voipScoreState.f166257d) || (i16 = voipScoreState.f166258e) <= 0 || (jLongValue > 0 && jP - jLongValue <= i16 * 86400000)) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipScoreState", "needShowScoreDialog, exceed limit", null);
                z16 = true;
            }
            if (z16) {
                yc4.v.fa().f166574a.f166394a.O.getClass();
                long jP2 = g9.p();
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Long.valueOf(jP2));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipScoreState", "markShowScoreDialog %s", Long.valueOf(jP2));
                Intent intent = new Intent(p0(), (Class<?>) VoipScoreDialog.class);
                intent.putExtra("key_score_state", yc4.v.fa().f166574a.f166394a.O);
                if (!(p0() instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                Context contextP0 = p0();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(contextP0, arrayList.toArray(), "com/tencent/mm/plugin/voip/model/NewVoipMgr", "finish", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextP0.startActivity((Intent) arrayList.get(0));
                ie0.a.f(contextP0, "com/tencent/mm/plugin/voip/model/NewVoipMgr", "finish", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        yc4.v.fa().f166574a.f166394a.O = new VoipScoreState();
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 11;
        voipEvent.e();
        VoipCallingStatusEvent voipCallingStatusEvent = new VoipCallingStatusEvent();
        voipCallingStatusEvent.f52283g.f214197d = 11;
        voipCallingStatusEvent.e();
        if (!this.Q) {
            nd4.d0.j(yc4.v.fa().m(), yc4.v.fa().n(), !this.f166336r ? 1 : 0, 4);
            this.Q = true;
        }
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(40);
        lm0.b.f298742a.c();
        if (b16 != false && (str = this.f166331p) != null) {
            tl3.b0.f365481a.h(this.f166336r, str, z17, this.R);
        }
        sd4.c cVar2 = sd4.c.f354941a;
        sd4.c.f354942b = null;
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void o() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onNetWorkChangeMobileNet", null);
        if (this.f166324g != null) {
            this.f166324g.x1();
        }
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279498c = Long.valueOf(yc4.v.fa().f166595v != 0 ? x8.H1(yc4.v.fa().f166595v) : 0L);
    }

    public final String o0(long j16) {
        return String.format("%02d:%02d", Long.valueOf(j16 / 60), Long.valueOf(j16 % 60));
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean p() {
        int i16 = this.f166338t;
        long j16 = this.f166339u;
        long j17 = this.f166340v;
        boolean zA = fd4.f.f227957a.a();
        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
        voIPShortcutAnswerReportStruct.f58752d = i16;
        voIPShortcutAnswerReportStruct.f58753e = j16;
        voIPShortcutAnswerReportStruct.f58754f = (int) j17;
        voIPShortcutAnswerReportStruct.f58755g = zA ? 1 : 0;
        voIPShortcutAnswerReportStruct.f58756h = 0;
        voIPShortcutAnswerReportStruct.f58757i = 0;
        voIPShortcutAnswerReportStruct.o();
        voIPShortcutAnswerReportStruct.k();
        return e0();
    }

    public Context p0() {
        Context contextJ4 = this.f166324g != null ? this.f166324g.J4() : null;
        return contextJ4 == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : contextJ4;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean q() {
        return h0(true);
    }

    public boolean q0() {
        if (!this.f166322e.b(4103)) {
            return false;
        }
        int i16 = this.f166338t;
        long j16 = this.f166339u;
        long j17 = this.f166340v;
        boolean zA = fd4.f.f227957a.a();
        boolean z16 = this.f166336r;
        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
        voIPShortcutAnswerReportStruct.f58752d = i16;
        voIPShortcutAnswerReportStruct.f58753e = j16;
        voIPShortcutAnswerReportStruct.f58754f = (int) j17;
        voIPShortcutAnswerReportStruct.f58755g = zA ? 1 : 0;
        voIPShortcutAnswerReportStruct.f58756h = 0;
        voIPShortcutAnswerReportStruct.f58757i = z16 ? 6 : 1;
        voIPShortcutAnswerReportStruct.o();
        voIPShortcutAnswerReportStruct.k();
        r0(4103);
        yc4.v.fa().k();
        return true;
    }

    public final void r0(int i16) {
        String str;
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "hangupTalkingOrCancelInvite", null);
        if (true == f0()) {
            this.f166342x = i16;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = nd4.n0.h(this.f166322e.f310485a) ? context.getString(R.string.kaa, o0(x8.H1(this.B))) : this.f166336r ? context.getString(R.string.ka3) : context.getString(R.string.ka2);
        String strH1 = this.f166334q.h1();
        if (this.f166337s) {
            int i18 = i8.f183483g2;
            str = "voip_content_video";
        } else {
            int i19 = i8.f183483g2;
            str = "voip_content_voice";
        }
        c2.d(strH1, str, this.f166336r ? 1 : 0, 6, string);
        if (!this.f166336r || nd4.n0.h(this.f166322e.f310485a)) {
            this.f166328m = true;
            this.f166329n = true;
            yc4.v.fa().r();
            if (4096 == this.f166342x) {
                C0(i16);
                k0();
                return;
            }
            return;
        }
        B0();
        if (this.f166336r && !nd4.n0.h(this.f166322e.f310485a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "hangupVoipButton OnClick call cancelCall", null);
            i2 i2VarFa = yc4.v.fa();
            i2VarFa.getClass();
            jd4.q qVar = jd4.q.f279496a;
            jd4.q.f279499d = jd4.o.f279487e;
            e3 e3Var = i2VarFa.f166574a;
            StringBuilder sb6 = new StringBuilder("cancelCall, roomId:");
            g1 g1Var = e3Var.f166394a;
            sb6.append(g1Var.f166478x.f166832q);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", sb6.toString(), null);
            v2protocal v2protocalVar = g1Var.f166478x;
            if (v2protocalVar.f166832q == 0 && v2protocalVar.f166844u == 0) {
                e3Var.n();
            } else {
                int i26 = g1Var.f166454a;
                if (i26 == 1) {
                    i17 = 0;
                } else {
                    i17 = 2;
                    if (i26 == 2 || i26 == 3) {
                        i17 = 1;
                    } else if (i26 != 4) {
                        i17 = 3;
                    }
                }
                l1 l1Var = v2protocalVar.Q1;
                l1Var.f166663a = i17;
                l1Var.f166676m = 3;
                if (i26 < 6) {
                    l1Var.f166678o = 1;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11521, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 1, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()));
                e3Var.b(1);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "hangupVoipButton OnClick call hangUp", null);
        yc4.v.fa().r();
        if (4096 == this.f166342x) {
            C0(i16);
            k0();
        }
    }

    public boolean s0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "isMinimized mUIType: " + this.E, null);
        if (2 != this.E) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "already is widget", null);
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean t() {
        int i16 = this.f166338t;
        long j16 = this.f166339u;
        long j17 = this.f166340v;
        boolean zA = fd4.f.f227957a.a();
        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
        voIPShortcutAnswerReportStruct.f58752d = i16;
        voIPShortcutAnswerReportStruct.f58753e = j16;
        voIPShortcutAnswerReportStruct.f58754f = (int) j17;
        voIPShortcutAnswerReportStruct.f58755g = zA ? 1 : 0;
        voIPShortcutAnswerReportStruct.f58756h = 0;
        voIPShortcutAnswerReportStruct.f58757i = 2;
        voIPShortcutAnswerReportStruct.o();
        voIPShortcutAnswerReportStruct.k();
        return w0(true);
    }

    public void t0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onShowRecallTip() called with: reason = [" + i16 + "]", null);
        if (j0.d()) {
            this.R = true;
            c2.b(this.f166334q.h1(), i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "" : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.n2t) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka7) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka6) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka8), this.f166337s, 0L, i16);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void u() {
        if (this.f166324g != null) {
            this.f166324g.u();
        }
    }

    public boolean u0(di5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onSwitchCamera", null);
        if (this.f166323f != null) {
            yc4.v.aa().getClass();
            m0(9);
            vd4.p1 p1Var = this.f166323f;
            p1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPRenderMgr", "onSwitchCamera", null);
            vd4.x1 x1Var = p1Var.f381093g;
            if (x1Var != null) {
                vd4.h1 h1Var = new vd4.h1(p1Var, lVar);
                vd4.c0 c0Var = x1Var.f381147b;
                if (c0Var != null) {
                    c0Var.b(new vd4.b0(c0Var, h1Var));
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11079, 1);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean v() {
        return h0(false);
    }

    public void v0(com.tencent.mm.plugin.voip.ui.f fVar, int i16) {
        SurfaceTexture surfaceTexture;
        vd4.q qVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onVoipUICreated, uiType: %s,  mVoicePlayDevice: %s", Integer.valueOf(i16), this.A);
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(40);
        yc4.v.fa().b(this.f166331p, this.f166337s, false, this.f166339u);
        if (1 == i16) {
            if (this.f166324g != null) {
                this.f166324g.M4(false);
            }
            m0(13);
            i2 i2VarFa = yc4.v.fa();
            long jCurrentTimeMillis = i2VarFa.f166574a.f166394a.f166478x.f166823n > 0 ? System.currentTimeMillis() - i2VarFa.f166574a.f166394a.f166478x.f166823n : 0L;
            v2protocal v2protocalVar = i2VarFa.f166574a.f166394a.f166478x;
            v2protocalVar.f166826o += jCurrentTimeMillis;
            v2protocalVar.f166823n = 0L;
        } else if (2 == i16) {
            yc4.v.fa().f166574a.f166394a.f166478x.f166823n = System.currentTimeMillis();
        }
        if (yc4.v.fa().f166574a.i()) {
            this.f166346z = true;
        }
        vd4.p1 p1Var = this.f166323f;
        if (p1Var != null) {
            boolean z16 = 1 == i16;
            if (p1Var.H == null) {
                e4 e4Var = new e4("CameraPreviewInvalidChecker", (com.tencent.mm.sdk.platformtools.d4) new vd4.w0(p1Var), true);
                p1Var.H = e4Var;
                e4Var.c(0L, 1000L);
            }
            yc4.v.aa().f269431k = z16;
            if (z16) {
                for (int i17 = 0; i17 < 2; i17++) {
                    vd4.p0 p0Var = p1Var.f381106t;
                    if (i17 == 0) {
                        vd4.o0 o0Var = p0Var.f381084a;
                        surfaceTexture = o0Var.f381079a;
                        qVar = o0Var.f381080b;
                    } else {
                        vd4.o0 o0Var2 = p0Var.f381085b;
                        surfaceTexture = o0Var2.f381079a;
                        qVar = o0Var2.f381080b;
                    }
                    if (qVar == null) {
                        break;
                    }
                    vd4.x1 x1Var = p1Var.f381093g;
                    if (x1Var != null) {
                        x1Var.a(qVar, i17);
                    }
                    p1Var.k(qVar, i17);
                    if (i17 == 0) {
                        vd4.o0 o0Var3 = p0Var.f381084a;
                        o0Var3.f381079a = surfaceTexture;
                        o0Var3.f381080b = qVar;
                    } else {
                        vd4.o0 o0Var4 = p0Var.f381085b;
                        o0Var4.f381079a = surfaceTexture;
                        o0Var4.f381080b = qVar;
                    }
                    vd4.x1 x1Var2 = p1Var.f381093g;
                    if (x1Var2 != null) {
                        vd4.d2 d2Var = x1Var2.f381148c;
                        if (d2Var != null) {
                            if (i17 == 0) {
                                d2Var.f381066g = qVar;
                            } else {
                                d2Var.f381067h = qVar;
                            }
                        }
                        vd4.n0 n0Var = x1Var2.f381149d;
                        if (n0Var != null) {
                            if (i17 == 0) {
                                n0Var.f381066g = qVar;
                            } else {
                                n0Var.f381067h = qVar;
                            }
                        }
                    }
                    if (x1Var2 != null) {
                        x1Var2.d();
                    }
                }
            }
            p1Var.f381101o.f279445a.a(z16 ? 23 : 24);
        }
        this.f166324g = fVar;
        this.E = i16;
        ((nd4.m0) this.f166321d).i(this.f166324g);
        this.f166324g.B1(-1, this.f166322e.f310485a);
        this.f166324g.j5(this.B);
        if (this.f166324g instanceof Activity) {
            ((WindowManager) ((Activity) this.f166324g).getSystemService("window")).getDefaultDisplay().getRotation();
        }
    }

    public final boolean w0(boolean z16) {
        String str;
        if (!z16) {
            nd4.o0 o0Var = this.f166322e;
            if (o0Var == null || !o0Var.b(4099)) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onRejectVoiceInvite", null);
        } else {
            if (!this.f166322e.b(4099)) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onRejectVideoInvite", null);
        }
        String strH1 = this.f166334q.h1();
        if (this.f166337s) {
            int i16 = i8.f183483g2;
            str = "voip_content_video";
        } else {
            int i17 = i8.f183483g2;
            str = "voip_content_voice";
        }
        boolean z17 = this.f166336r;
        c2.d(strH1, str, z17 ? 1 : 0, 6, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kae));
        B0();
        final i2 i2VarFa = yc4.v.fa();
        final String str2 = i2VarFa.f166574a.f166414u;
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.voip.model.i2$$e
            @Override // java.lang.Runnable
            public final void run() {
                bd4.c1 c1Var;
                i2 i2Var = i2VarFa;
                i2Var.getClass();
                if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    String strFa = ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa();
                    String str3 = str2;
                    if (strFa.equals(str3) || (c1Var = i2Var.f166597x) == null || str3 == null) {
                        return;
                    }
                    c1Var.z(com.tencent.mm.sdk.platformtools.a3.f181960a, str3);
                }
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 300L, false);
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279493n;
        i2VarFa.f166574a.m();
        C0(4099);
        k0();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean x() {
        return q0();
    }

    public void x0(String str, int i16) {
        int i17 = yc4.v.aa().f269438r == 0 ? 2 : 4;
        long j16 = this.f166338t;
        long j17 = this.f166339u;
        long j18 = this.f166340v;
        boolean z16 = this.f166336r;
        long j19 = i17;
        StringBuilder sb6 = new StringBuilder();
        ((nd4.m0) this.f166321d).f310473u.getClass();
        sb6.append(((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).fa().c());
        sb6.append("#");
        sb6.append(str);
        String audioDeviceType = sb6.toString();
        kotlin.jvm.internal.o.g(audioDeviceType, "audioDeviceType");
        VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
        voipButtonStatusStruct.f58780d = j16;
        voipButtonStatusStruct.f58781e = j17;
        voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
        voipButtonStatusStruct.p(String.valueOf(i16));
        voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
        voipButtonStatusStruct.f58786j = j19;
        voipButtonStatusStruct.f58785i = System.currentTimeMillis();
        voipButtonStatusStruct.q(audioDeviceType);
        voipButtonStatusStruct.k();
    }

    public void y0() {
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.plugin.voip.model.d0$$d
            @Override // di5.l
            public final Object invoke(Object obj) {
                d0 d0Var = this.f166349d;
                Boolean bool = (Boolean) obj;
                if (d0Var.f166324g == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onSensorEvent, voipUI is null, ignore", null);
                    return -1L;
                }
                if ((!d0Var.f166336r && !nd4.n0.h(d0Var.f166322e.f310485a)) || nd4.n0.g(d0Var.f166322e.f310485a)) {
                    return -1L;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onSensorEvent, isOn: %s", bool);
                d0Var.f166324g.setScreenEnable(bool.booleanValue());
                d0Var.f166326i = bool.booleanValue();
                boolean z16 = x8.f182599a;
                return Long.valueOf(SystemClock.elapsedRealtime());
            }
        };
        nd4.m0 m0Var = (nd4.m0) this.f166321d;
        m0Var.getClass();
        m0Var.n();
        q3 q3Var = m0Var.f310453a;
        if (q3Var != null) {
            q3Var.post(new nd4.h0(m0Var, lVar));
        }
    }

    public void z0(jt.r0 r0Var) {
        int i16 = r0Var.f284104a;
        if (i16 != 2) {
            ((nd4.m0) this.f166321d).n();
        } else {
            jt.r0 r0Var2 = this.A;
            if (r0Var2 == null) {
                if (!nd4.n0.g(this.f166322e.f310485a)) {
                    y0();
                }
            } else if (r0Var2.f284104a != 2 && i16 == 2) {
                y0();
            }
        }
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279502g.add(new oh5.l(Integer.valueOf(r0Var.f284104a), Long.valueOf(yc4.v.fa().f166595v != 0 ? x8.H1(yc4.v.fa().f166595v) : 0L)));
        this.A = r0Var;
    }
}
