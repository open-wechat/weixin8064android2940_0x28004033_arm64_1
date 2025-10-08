package bi1;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import b94.j4;
import b94.l3;
import b94.n3;
import b94.t3;
import b94.w3;
import b94.y3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingFloatBallAddedChangedEvent;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelViewNew;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.unit_rc.BaseObjectDef;
import f74.b6;
import f74.k8;
import f74.v5;
import gf5.ad0;
import gf5.cb0;
import gf5.jx;
import gf5.kb0;
import gf5.rb0;
import gf5.sb0;
import gf5.t00;
import gf5.ta0;
import gf5.tc0;
import gf5.yc0;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import pa0.d3;
import pa0.f3;
import pa0.i3;
import pa0.k3;
import pa0.m4;
import urgen.ur_0025.UR_5769;
import urgen.ur_0025.UR_D33E;
import urgen.ur_0025.UR_F530;
import urgen.ur_2BA9.UR_A847;
import vj.aa;
import vj.g9;
import vj.i9;
import vj.k9;
import vj.ka;
import vj.s8;
import vj.t8;
import vj.u8;
import vj.v8;
import vj.w8;

/* loaded from: classes9.dex */
public final class a0 extends com.tencent.mm.plugin.ball.service.d implements wt.a0, j4, t3, b94.y {
    public long A;
    public ta0 B;
    public Map C;
    public final oh5.g D;
    public final ji1.v E;
    public ka F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f16233J;
    public final t K;

    /* renamed from: n */
    public final oh5.g f16234n = oh5.h.a(y.f16306d);

    /* renamed from: o */
    public final oh5.g f16235o = oh5.h.a(x.f16305d);

    /* renamed from: p */
    public final oh5.g f16236p;

    /* renamed from: q */
    public boolean f16237q;

    /* renamed from: r */
    public boolean f16238r;

    /* renamed from: s */
    public gi1.b f16239s;

    /* renamed from: t */
    public boolean f16240t;

    /* renamed from: u */
    public boolean f16241u;

    /* renamed from: v */
    public boolean f16242v;

    /* renamed from: w */
    public boolean f16243w;

    /* renamed from: x */
    public boolean f16244x;

    /* renamed from: y */
    public boolean f16245y;

    /* renamed from: z */
    public boolean f16246z;

    public a0() {
        oh5.h.a(v.f16302d);
        this.f16236p = oh5.h.a(d.f16251d);
        oh5.h.a(new l(this));
        oh5.h.a(new u(this));
        this.f16238r = true;
        this.B = ta0.TingAppDisplayMode_Unknown;
        this.D = oh5.h.a(w.f16304d);
        this.E = new ji1.v();
        this.F = ka.f383151f;
        oh5.g gVarA = oh5.h.a(new r(this));
        this.G = oh5.h.a(new n(this));
        this.H = oh5.h.a(i.f16264d);
        this.I = oh5.h.a(new h(this));
        this.f16233J = oh5.h.a(new k(this));
        c cVar = new c(this);
        this.K = new t(this);
        x(36, "AudioPanelFloatBall");
        A1().f87673f = 23;
        cVar.alive();
        w8 w8Var = (w8) bv4.n0.c(w8.class);
        q listener = (q) ((oh5.n) gVarA).getValue();
        k3 k3Var = (k3) w8Var;
        k3Var.getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        k3Var.f326008f.add(listener);
    }

    public static final void g2(a0 a0Var, aa aaVar) {
        yc0 yc0VarC;
        cb0 cb0VarB;
        a0Var.getClass();
        Objects.toString(aaVar);
        do5.j jVarNa = ((k8) ((i9) bv4.n0.c(i9.class))).Na();
        jx jxVarB = null;
        ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
        t8 t8Var = (t8) bv4.n0.c(t8.class);
        int iYa = ((k8) a0Var.j2()).ya();
        int i16 = ((k8) a0Var.j2()).Ba().f383156d;
        kb0 kb0VarB = ad0VarJ0 != null ? ad0VarJ0.b() : null;
        if (ad0VarJ0 != null && (yc0VarC = ad0VarJ0.c()) != null && (cb0VarB = yc0VarC.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        ((f3) t8Var).aa(iYa, i16, aaVar, kb0VarB, jxVarB);
    }

    @Override // b94.y
    public void G() {
        if (this.f16237q) {
            return;
        }
        this.f16237q = true;
    }

    @Override // b94.t3
    public void P(String sessionId, float f16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void P1() {
        boolean zAa = ((i3) ((v8) bv4.n0.c(v8.class))).aa();
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent fromFloatBall: " + zAa, null);
        if (zAa) {
            i3 i3Var = (i3) ((v8) bv4.n0.c(v8.class));
            TingFlutterActivity tingFlutterActivity = i3Var.f325980e;
            if (tingFlutterActivity != null) {
                tingFlutterActivity.finish();
            }
            i3Var.ga(null);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean R1() {
        return ((i3) ((v8) bv4.n0.c(v8.class))).aa();
    }

    @Override // b94.t3
    public void S(t00 response, long j16, byte[] extraData) {
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onResposne errorCode:" + j16, null);
    }

    @Override // b94.y
    public void d0(b94.u uVar) {
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public long getStrongPointer() {
        return 0L;
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public long getWeakPointer() {
        return 0L;
    }

    public final void h2(boolean z16) throws Resources.NotFoundException {
        String str;
        yc0 yc0VarC;
        cb0 cb0VarB;
        yc0 yc0VarC2;
        cb0 cb0VarB2;
        com.tencent.mm.protobuf.g gVar;
        StringBuilder sb6 = new StringBuilder("addAudioPanelFloatBall hasPer: ");
        sb6.append(this.f16245y);
        sb6.append(", askForFloatBallPermission: ");
        sb6.append(this.f16246z);
        sb6.append(", needEnterTranslation: ");
        sb6.append(this.f16238r);
        sb6.append(", floatBallAdded: ");
        sb6.append(z16);
        sb6.append(", title: ");
        gi1.b bVar = this.f16239s;
        jx jxVarB = null;
        sb6.append(bVar != null ? bVar.f394655h : null);
        m2.j("MicroMsg.AudioPanelFloatBallHelper", sb6.toString(), null);
        if (!this.f16245y) {
            if (!this.f16246z) {
                return;
            } else {
                this.f16246z = false;
            }
        }
        if (((Boolean) ((oh5.n) this.D).getValue()).booleanValue()) {
            BallInfo ballInfo = this.f87720d;
            gi1.b bVar2 = this.f16239s;
            ballInfo.f87651x = bVar2 != null ? bVar2.f394655h : null;
            ballInfo.H = 2;
            U1(2);
            BallInfo ballInfo2 = this.f87720d;
            BallInfo.BallButtonInfo ballButtonInfo = ballInfo2.f87642o;
            gi1.b bVar3 = this.f16239s;
            ballButtonInfo.f87657d = bVar3 != null ? bVar3.f394653f : false;
            ballInfo2.f87633J = false;
            ballInfo2.I = true;
            ballInfo2.f87646s = this.f16238r;
            Bundle extra = ballInfo2.G;
            kotlin.jvm.internal.o.f(extra, "extra");
            extra.putBoolean("key_state_float_ball_need_persist", true);
            gi1.b bVar4 = this.f16239s;
            if (bVar4 != null && (gVar = bVar4.f394652e) != null) {
                this.f87720d.G.putByteArray("key_state_float_ball_context_data", gVar.f181696a);
            }
        } else {
            U1(3);
            this.f87720d.f87638h = i2();
            i2().b(this.f16239s);
            i2().setOnCoverClickListener((View.OnClickListener) ((oh5.n) this.G).getValue());
            BallInfo ballInfo3 = this.f87720d;
            if (ballInfo3.f87639i == null) {
                ballInfo3.f87639i = new Point();
            }
            this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.zy);
            this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.zx);
            BallInfo ballInfo4 = this.f87720d;
            ballInfo4.f87633J = false;
            ballInfo4.I = true;
            ballInfo4.F = true;
            ballInfo4.L = false;
            ballInfo4.f87646s = this.f16238r;
            int i16 = ballInfo4.H;
            Boolean bool = ji1.w.f280213a;
            ballInfo4.H = i16 | 2048;
            ballInfo4.f87641n = 2;
            ka kaVar = this.F;
            boolean z17 = kaVar == ka.f383152g || kaVar == ka.f383153h;
            BallInfo.BallButtonInfo ballButtonInfo2 = ballInfo4.f87642o;
            ballButtonInfo2.f87657d = z17;
            ballButtonInfo2.f87658e = true;
            ballButtonInfo2.f87661h = true;
            gi1.b bVar5 = this.f16239s;
            int iA = x74.l.g(bVar5 != null ? bVar5.f394660p : 0) ? a3.a(R.color.FG_0) : a3.a(R.color.an);
            ballButtonInfo2.f87660g = iA;
            ballButtonInfo2.f87663m = iA;
            BallInfo.BallBlurInfo ballBlurInfo = this.f87720d.f87643p;
            gi1.b bVar6 = this.f16239s;
            ballBlurInfo.f87656f = x74.l.g(bVar6 != null ? bVar6.f394660p : 0) ? Integer.valueOf(a3.a(R.color.f)) : null;
            gi1.b bVar7 = this.f16239s;
            if (bVar7 == null || (str = bVar7.f394656i) == null) {
                str = "";
            }
            ballBlurInfo.f87654d = str;
            BallInfo.BallCollapseInfo ballCollapseInfo = this.f87720d.f87644q;
            ballCollapseInfo.f87669d = ((Boolean) ((oh5.n) ((d3) ((s8) bv4.n0.c(s8.class))).f325943d).getValue()).booleanValue();
            ballCollapseInfo.f87670e = ((d3) ((s8) bv4.n0.c(s8.class))).aa();
        }
        c1();
        g9 g9Var = (g9) bv4.n0.c(g9.class);
        tc0 tc0Var = tc0.TingReportAction_PageAppear;
        b6 b6Var = (b6) g9Var;
        b6Var.getClass();
        tc0Var.toString();
        b6Var.Ca(new v5(tc0Var));
        long jCurrentTimeMillis = System.currentTimeMillis();
        do5.j jVarNa = ((k8) ((i9) bv4.n0.c(i9.class))).Na();
        ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
        ji1.v vVar = this.E;
        if (z16) {
            vVar.c(zh1.y.f444809m, Long.valueOf(jCurrentTimeMillis));
            vVar.c(zh1.y.f444807h, Long.valueOf(jCurrentTimeMillis));
            vVar.c(zh1.y.f444805f, Long.valueOf(jCurrentTimeMillis));
            vVar.c(zh1.y.f444804e, Long.valueOf(jCurrentTimeMillis));
        } else {
            vVar.c(zh1.y.f444803d, Long.valueOf(jCurrentTimeMillis));
            vVar.c(zh1.y.f444804e, Long.valueOf(jCurrentTimeMillis));
            t8 t8Var = (t8) bv4.n0.c(t8.class);
            ((f3) t8Var).ma(((k8) j2()).ya(), ((k8) j2()).Ba().f383156d, ad0VarJ0 != null ? ad0VarJ0.b() : null, (ad0VarJ0 == null || (yc0VarC2 = ad0VarJ0.c()) == null || (cb0VarB2 = yc0VarC2.b()) == null) ? null : cb0VarB2.b());
        }
        t8 t8Var2 = (t8) bv4.n0.c(t8.class);
        int iYa = ((k8) j2()).ya();
        ka kaVarBa = ((k8) j2()).Ba();
        kb0 kb0VarB = ad0VarJ0 != null ? ad0VarJ0.b() : null;
        if (ad0VarJ0 != null && (yc0VarC = ad0VarJ0.c()) != null && (cb0VarB = yc0VarC.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        ((f3) t8Var2).ga(iYa, kaVarBa.f383156d, kb0VarB, jxVarB);
        do5.v vVar2 = (do5.v) ((oh5.n) ((k8) ((i9) bv4.n0.c(i9.class))).f226804m).getValue();
        if (vVar2 != null) {
            UR_A847.UR_64F5(((do5.w) vVar2).getCppPointer(), this.K);
        }
    }

    public final FloatBallAudioPanelViewNew i2() {
        return (FloatBallAudioPanelViewNew) ((oh5.n) this.H).getValue();
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public boolean isProxy() {
        return false;
    }

    public final i9 j2() {
        return (i9) this.f16235o.getValue();
    }

    public final k9 k2() {
        return (k9) ((oh5.n) this.f16234n).getValue();
    }

    public final void l2() {
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "ignoreNextPauseEvent", null);
        this.f16243w = true;
    }

    public void m2() {
        m2.s("MicroMsg.AudioPanelFloatBallHelper", "markAskForFloatBallPermission", null);
        this.f16246z = true;
    }

    @Override // b94.t3
    public void n0(rb0 event, byte[] extraData) {
        sb0 sb0VarA;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        if (event == rb0.TingMusicChatBizEventFirstSpeaking || event == rb0.TingMusicChatBizEventIsSpeakingChanged || event == rb0.TingMusicChatBizEventDidStartRecordingChanged) {
            ka kaVar = this.F;
            w3 w3Var = (w3) ((oh5.n) this.f16236p).getValue();
            if (w3Var != null) {
                sb0VarA = sb0.a(UR_F530.UR_7AF2(((y3) w3Var).getCppPointer()));
                kotlin.jvm.internal.o.d(sb0VarA);
            } else {
                sb0VarA = null;
            }
            t2(kaVar, sb0VarA);
            return;
        }
        if (event == rb0.TingMusicChatBizEventRecordTimeTooShort) {
            Context context = a3.f181960a;
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = a3.f181964e.getString(R.string.o3u);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
        }
    }

    public void n2(int i16, Integer num) {
        yc0 yc0VarC;
        cb0 cb0VarB;
        Activity activity;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "removeAudioPanelFloatBall closeType: " + i16, null);
        if (B1()) {
            l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
            if (l3VarIa != null) {
                UR_5769.UR_60B4(((n3) l3VarIa).getCppPointer());
            }
            x74.l lVar = x74.l.f421331a;
            WeakReference weakReference = com.tencent.mm.app.x.INSTANCE.f51243h;
            if (kotlin.jvm.internal.o.b((weakReference == null || (activity = (Activity) weakReference.get()) == null) ? null : activity.getLocalClassName(), "ui.LauncherUI")) {
                x74.l.f421335e = null;
                BaseObjectDef baseObjectDefIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
                if (baseObjectDefIa != null) {
                    urgen.ur_2BA9.UR_5769.UR_82F8(((do5.u) baseObjectDefIa).getCppPointer(), 1);
                }
                m2.j("MicroMsg.TingMusicUtils", "onRemoveAudioFloatBall", null);
            }
            a0();
            g9 g9Var = (g9) bv4.n0.c(g9.class);
            tc0 tc0Var = tc0.TingReportAction_PageDisappear;
            b6 b6Var = (b6) g9Var;
            b6Var.getClass();
            tc0Var.toString();
            b6Var.Ca(new v5(tc0Var));
        }
        if (this.f16240t) {
            zh1.y yVar = zh1.y.f444810n;
            ji1.v vVar = this.E;
            zh1.z.a(vVar, yVar, null, 2, null);
            vVar.b();
            do5.j jVarNa = ((k8) ((i9) bv4.n0.c(i9.class))).Na();
            ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
            ((f3) ((t8) bv4.n0.c(t8.class))).da(((k8) j2()).ya(), ((k8) j2()).Ba().f383156d, i16, num, ad0VarJ0 != null ? ad0VarJ0.b() : null, (ad0VarJ0 == null || (yc0VarC = ad0VarJ0.c()) == null || (cb0VarB = yc0VarC.b()) == null) ? null : cb0VarB.b(), this.E);
            vVar.d();
        }
        gi1.b bVar = this.f16239s;
        if (bVar != null) {
            bVar.f394654g = false;
            bVar.f394653f = false;
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).Ba(bVar);
        }
        p2(false);
        this.f16239s = null;
        this.C = null;
        gi1.b bVarMa = ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).ma();
        Object[] objArr = new Object[1];
        objArr[0] = bVarMa != null ? Integer.valueOf(bVarMa.f394651d) : null;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "stopCurrentAudioPanelTask bizType: %s", objArr);
        if (bVarMa != null) {
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).M1(bVarMa);
        }
        this.A = System.currentTimeMillis();
        do5.v vVar2 = (do5.v) ((oh5.n) ((k8) ((i9) bv4.n0.c(i9.class))).f226804m).getValue();
        if (vVar2 != null) {
            UR_A847.UR_22E4(((do5.w) vVar2).getCppPointer(), this.K);
        }
        this.B = ta0.TingAppDisplayMode_Unknown;
        w3 w3Var = (w3) ((oh5.n) this.f16236p).getValue();
        if (w3Var != null) {
            UR_F530.UR_89F6(((y3) w3Var).getCppPointer());
        }
    }

    @Override // com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
    }

    public final void p2(boolean z16) {
        this.f16240t = z16;
        if (z16) {
            return;
        }
        TingFloatBallAddedChangedEvent tingFloatBallAddedChangedEvent = new TingFloatBallAddedChangedEvent();
        tingFloatBallAddedChangedEvent.f52235g.f214686a = false;
        tingFloatBallAddedChangedEvent.e();
    }

    public final void q2(boolean z16) {
        ((f74.j4) ((u8) bv4.n0.c(u8.class))).ga(z16);
    }

    public final void r2(boolean z16) {
        ((f74.j4) ((u8) bv4.n0.c(u8.class))).fa(z16);
        if (!z16) {
            q2(false);
            return;
        }
        i9 i9VarMa = ((m4) ((k9) bv4.n0.c(k9.class))).Ma();
        if (i9VarMa != null ? ((k8) i9VarMa).Pa() : false) {
            q2(true);
        }
    }

    public final void s2() {
        com.tencent.mm.protobuf.g gVar;
        if (!((Boolean) ((oh5.n) this.D).getValue()).booleanValue()) {
            ah0.v.V(new z(this));
            return;
        }
        gi1.b bVar = this.f16239s;
        b2(bVar != null ? bVar.f394655h : null);
        BallInfo ballInfo = this.f87720d;
        BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
        gi1.b bVar2 = this.f16239s;
        ballButtonInfo.f87657d = bVar2 != null ? bVar2.f394653f : false;
        Bundle extra = ballInfo.G;
        kotlin.jvm.internal.o.f(extra, "extra");
        extra.putBoolean("key_state_float_ball_need_persist", true);
        gi1.b bVar3 = this.f16239s;
        if (bVar3 != null && (gVar = bVar3.f394652e) != null) {
            this.f87720d.G.putByteArray("key_state_float_ball_context_data", gVar.f181696a);
        }
        G0();
    }

    public final void t2(ka kaVar, sb0 sb0Var) {
        String strJ;
        Objects.toString(kaVar);
        BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
        boolean z16 = true;
        ballButtonInfo.f87657d = kaVar == ka.f383152g || kaVar == ka.f383153h;
        ballButtonInfo.f87658e = true;
        ballButtonInfo.f87661h = true;
        gi1.b bVar = this.f16239s;
        int iA = x74.l.g(bVar != null ? bVar.f394660p : 0) ? a3.a(R.color.FG_0) : a3.a(R.color.an);
        ballButtonInfo.f87660g = iA;
        ballButtonInfo.f87663m = iA;
        int i16 = sb0Var == null ? -1 : b.f16247a[sb0Var.ordinal()];
        if (i16 == 1) {
            strJ = a3.j(R.string.oa5);
        } else if (i16 == 2) {
            strJ = a3.j(R.string.oa7);
        } else if (i16 == 3) {
            strJ = a3.j(R.string.oa6);
        } else if (i16 != 4) {
            strJ = "";
        } else {
            gi1.b bVar2 = this.f16239s;
            strJ = bVar2 != null ? bVar2.f394655h : null;
        }
        if (strJ != null && strJ.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            b2(strJ);
        }
        W1(this.f87720d.f87642o);
    }

    public void u2() {
        ta0 ta0Var;
        int i16 = b94.b.f13451d;
        b94.a aVar = (b94.a) UR_D33E.UR_1332();
        ta0 ta0Var2 = ta0.TingAppDisplayMode_Unknown;
        if (aVar != null) {
            int iUR_84AF = UR_D33E.UR_84AF(((b94.b) aVar).getCppPointer());
            if (iUR_84AF != 0) {
                if (iUR_84AF == 1) {
                    ta0Var = ta0.TingAppDisplayMode_BottomBarPlayer;
                } else if (iUR_84AF == 2) {
                    ta0Var = ta0.TingAppDisplayMode_FullscreenPlayer;
                } else if (iUR_84AF != 3) {
                    ta0Var2 = null;
                } else {
                    ta0Var = ta0.TingAppDisplayMode_NonePlayer;
                }
                ta0Var2 = ta0Var;
            }
            kotlin.jvm.internal.o.d(ta0Var2);
        }
        this.B = ta0Var2;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "updateFlutterDisplayMode, lastExitFlutterDisplayMode:" + this.B, null);
    }

    @Override // b94.t3
    public void w(String sessionId, sb0 status) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(status, "status");
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onStatusChanged sessionId:" + sessionId + " status:" + status, null);
        t2(this.F, status);
    }
}
