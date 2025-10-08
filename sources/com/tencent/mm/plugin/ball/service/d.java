package com.tencent.mm.plugin.ball.service;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.x8;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class d implements zh1.t {

    /* renamed from: d */
    public BallInfo f87720d;

    /* renamed from: e */
    public int f87721e;

    /* renamed from: f */
    public boolean f87722f = false;

    /* renamed from: g */
    public boolean f87723g = false;

    /* renamed from: h */
    public final zh1.x f87724h;

    /* renamed from: i */
    public final com.tencent.mm.plugin.ball.ui.v0 f87725i;

    /* renamed from: m */
    public final ResultReceiver f87726m;

    public d() {
        final Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
        new ResultReceiver(handlerCreateFreeHandler, this) { // from class: com.tencent.mm.plugin.ball.service.FloatBallHelper$ResultReceiverImpl

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f87684d;

            {
                this.f87684d = new WeakReference(this);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                d dVar;
                WeakReference weakReference = this.f87684d;
                if (weakReference == null || (dVar = (d) weakReference.get()) == null || i16 != 2 || bundle == null) {
                    return;
                }
                boolean z16 = bundle.getBoolean("can_add_float_ball_when_hide", false);
                if (z16 && dVar.q1()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "autoAddFloatBall onReceiveResult add new after remove floatBall done", null);
                    dVar.A1().f87678n = 1;
                    dVar.H1(true, 7);
                } else if (dVar.f87720d != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "autoAddFloatBall onReceiveResult not add, canAdd: %b", Boolean.valueOf(z16));
                    dVar.A1().f87678n = 2;
                    ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().h(dVar.f87720d);
                }
            }
        };
        final Handler handlerCreateFreeHandler2 = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
        this.f87726m = new ResultReceiver(handlerCreateFreeHandler2, this) { // from class: com.tencent.mm.plugin.ball.service.FloatBallHelper$ResultReceiverImpl2

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f87685d;

            {
                this.f87685d = new WeakReference(this);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                d dVar = (d) this.f87685d.get();
                if (dVar == null) {
                }
                switch (i16) {
                    case 1:
                        if (bundle == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(ADD_BALL_INFO), no resultData", Integer.valueOf(i16));
                            break;
                        } else {
                            int i17 = bundle.getInt("type", 0);
                            String string = bundle.getString("key", null);
                            if (i17 == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(ADD_BALL_INFO), no type", Integer.valueOf(i16));
                                break;
                            } else {
                                dVar.I1(i17, string);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(ADD_BALL_INFO), type:%d, key: %s", Integer.valueOf(i16), Integer.valueOf(i17), string);
                                break;
                            }
                        }
                    case 2:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(UPDATE_BALL_INFO)", Integer.valueOf(i16));
                        break;
                    case 3:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(REMOVE_BALL_INFO)", Integer.valueOf(i16));
                        dVar.O1();
                        break;
                    case 4:
                        boolean zR1 = dVar.R1();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(FINISH_WHEN_SWITCH_BALL), openFromFloatBall:%s", Integer.valueOf(i16), Boolean.valueOf(zR1));
                        if (zR1) {
                            dVar.P1();
                            break;
                        }
                        break;
                    case 5:
                        if (bundle == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(BALL_INFO_COUNT_CHANGED), no resultData", Integer.valueOf(i16));
                            break;
                        } else {
                            int i18 = bundle.getInt("ActiveCount", 0);
                            dVar.K1(i18);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(BALL_INFO_COUNT_CHANGED), activeCount:%s", Integer.valueOf(i16), Integer.valueOf(i18));
                            break;
                        }
                    case 6:
                        if (bundle == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_PLAY_BUTTON), no resultData", Integer.valueOf(i16));
                            break;
                        } else {
                            int i19 = bundle.getInt("type", 0);
                            String string2 = bundle.getString("key", null);
                            if (i19 == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_PLAY_BUTTON), no type", Integer.valueOf(i16));
                                break;
                            } else {
                                dVar.M1(i19, string2);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_PLAY_BUTTON), type:%d, key: %s", Integer.valueOf(i16), Integer.valueOf(i19), string2);
                                break;
                            }
                        }
                    case 7:
                        if (bundle == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_DELETE_BUTTON), no resultData", Integer.valueOf(i16));
                            break;
                        } else {
                            int i26 = bundle.getInt("type", 0);
                            String string3 = bundle.getString("key", null);
                            if (i26 == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_DELETE_BUTTON), no type", Integer.valueOf(i16));
                                break;
                            } else {
                                dVar.L1(i26, string3);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_DELETE_BUTTON), type:%d, key: %s", Integer.valueOf(i16), Integer.valueOf(i26), string3);
                                break;
                            }
                        }
                    case 8:
                        dVar.Q1();
                        break;
                    case 9:
                        if (bundle == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CALLBACK_FUNCTION), no resultData", Integer.valueOf(i16));
                            break;
                        } else {
                            int i27 = bundle.getInt("type", 0);
                            String string4 = bundle.getString("key", null);
                            int i28 = bundle.getInt("function_type", 0);
                            if (i27 == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CALLBACK_FUNCTION), no type", Integer.valueOf(i16));
                                break;
                            } else {
                                dVar.J1(i27, string4, i28, bundle.getBundle("function_param"));
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CALLBACK_FUNCTION), type:%d, key: %s", Integer.valueOf(i16), Integer.valueOf(i27), string4);
                                break;
                            }
                        }
                    case 10:
                        if (bundle == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_PLAY_MODE_SWITCH_BUTTON), no resultData", Integer.valueOf(i16));
                            break;
                        } else {
                            int i29 = bundle.getInt("type", 0);
                            String string5 = bundle.getString("key", null);
                            if (i29 == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_PLAY_MODE_SWITCH_BUTTON), no type", Integer.valueOf(i16));
                                break;
                            } else {
                                dVar.N1(i29, string5);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "onReceiveResult:%s(CLICK_PLAY_MODE_SWITCH_BUTTON), type:%d, key: %s", Integer.valueOf(i16), Integer.valueOf(i29), string5);
                                break;
                            }
                        }
                }
            }
        };
        this.f87724h = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        this.f87725i = new c(this);
    }

    public BallReportInfo A1() {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            return ballInfo.M;
        }
        throw new IllegalStateException("call FloatBallHelper#onCreate first");
    }

    public boolean B1() {
        zh1.x xVar = this.f87724h;
        return (xVar == null || xVar.p0(this.f87720d) == null) ? false : true;
    }

    public boolean C1() {
        return this instanceof com.tencent.mm.plugin.choosemsgfile.ui.b0;
    }

    public boolean D1() {
        return this.f87724h.U();
    }

    public void E1() {
        this.f87722f = false;
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.s0(this.f87720d);
        }
        if (this.f87720d != null) {
            this.f87723g = B1();
            T1();
            S1();
        }
    }

    public void F1() {
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.i(this.f87720d);
        }
        if (this.f87720d != null) {
            if (r1() && xVar != null) {
                xVar.j0(this.f87720d);
            }
            if (this.f87722f) {
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa().d(this.f87720d.M.f87673f, false, t1());
            }
        }
    }

    @Override // zh1.t
    public void G0() {
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.Q(this.f87720d);
        }
    }

    public void H1(boolean z16, int i16) {
    }

    public void I1(int i16, String str) {
    }

    public void J1(int i16, String str, int i17, Bundle bundle) {
    }

    public void K1(int i16) {
    }

    public void L1(int i16, String str) {
    }

    public void M1(int i16, String str) {
    }

    public void N1(int i16, String str) {
    }

    public void O1() {
    }

    public void P1() {
    }

    public void Q1() {
    }

    public boolean R1() {
        return this.f87723g;
    }

    public final void S1() {
        zh1.x xVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "removeMessageBallIfNeed enable: %b, isFromMessageFloatBall: %b, ballInfo.contentType: %d, originFloatBallType: %d", Boolean.valueOf(u1()), Boolean.valueOf(this.f87720d.f87634d == 20), Integer.valueOf(this.f87720d.f87635e), Integer.valueOf(this.f87721e));
        if (t1() && u1()) {
            if (!(this.f87720d.f87634d == 20) || (xVar = this.f87724h) == null) {
                return;
            }
            xVar.I(this.f87721e);
        }
    }

    public final void T1() {
        BallInfo ballInfo;
        if (t1()) {
            t1();
            BallInfo ballInfoC = null;
            if (t1() && (ballInfo = this.f87720d) != null) {
                String strS = com.tencent.mm.sdk.platformtools.r4.H(x1()).s(String.format("%s#%s", 20, ballInfo.f87637g));
                if (!x8.K0(strS)) {
                    try {
                        ballInfoC = BallInfo.c(new JSONObject(strS));
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallHelper", e16, "getCurrentBallFromMMKV:%s", this.f87720d);
                    }
                }
            }
            if (ballInfoC != null) {
                BallReportInfo ballReportInfo = this.f87720d.M;
                this.f87720d = ballInfoC;
                synchronized (ballInfoC) {
                    ballInfoC.o(ballReportInfo);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "replaceMessageBallIfNeed, replace current message ball reportInfo: %s", this.f87720d.M);
            }
        }
    }

    public void U1(int i16) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            ballInfo.f87636f = i16;
        }
    }

    public void V1(BallInfo.BallBlurInfo ballBlurInfo) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            BallInfo.BallBlurInfo ballBlurInfo2 = ballInfo.f87643p;
            ballBlurInfo2.getClass();
            ballBlurInfo2.f87654d = ballBlurInfo.f87654d;
            ballBlurInfo2.f87655e = ballBlurInfo.f87655e;
            ballBlurInfo2.f87656f = ballBlurInfo.f87656f;
            zh1.x xVar = this.f87724h;
            if (xVar != null) {
                xVar.c(this.f87720d);
            }
        }
    }

    public void W1(BallInfo.BallButtonInfo ballButtonInfo) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            ballInfo.f87642o.a(ballButtonInfo);
            zh1.x xVar = this.f87724h;
            if (xVar != null) {
                xVar.b(this.f87720d);
            }
        }
    }

    public void X1(String str, byte[] bArr) {
        if (this.f87720d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updateByteArrayExtra, %s", str);
            BallInfo ballInfo = this.f87720d;
            synchronized (ballInfo) {
                if (!x8.K0(str)) {
                    ballInfo.d();
                    ballInfo.G.putByteArray(str, bArr);
                }
            }
            G0();
        }
    }

    public void Y1(String str) {
        if (this.f87720d == null || x8.K0(str) || s1(this.f87720d.f87652y, str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updateDesc, desc:%s", str);
        this.f87720d.f87652y = str;
        G0();
    }

    public void Z1(boolean z16) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || ballInfo.f87633J == z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updateHidden, hidden:%s", Boolean.valueOf(z16));
        this.f87720d.f87633J = z16;
        G0();
    }

    @Override // zh1.t
    public void a0() {
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.P(this.f87720d);
        }
    }

    public void a2(String str) {
        if (this.f87720d == null || x8.K0(str) || s1(this.f87720d.f87645r, str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updateIcon, icon:%s", str);
        this.f87720d.f87645r = str;
        G0();
    }

    public void b2(String str) {
        if (this.f87720d == null || x8.K0(str)) {
            return;
        }
        if (str.length() > 50) {
            str = str.substring(0, 50);
        }
        if (s1(this.f87720d.f87651x, str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updateName, name:%s", str);
        this.f87720d.f87651x = str;
        G0();
    }

    @Override // zh1.t
    public void c1() {
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.v(this.f87720d);
        }
    }

    public void c2(boolean z16) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || ballInfo.I == z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updatePassive, passive:%s", Boolean.valueOf(z16));
        this.f87720d.I = z16;
        G0();
    }

    public void d2(int i16) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || ballInfo.H == i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "updateState, state:%s", Integer.valueOf(i16));
        this.f87720d.H = i16;
        G0();
    }

    public void e2(String str, String str2) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            if (ballInfo.i(str) && s1(this.f87720d.g(str, str2), str2)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.FloatBallHelper", "updateStringExtra, %s:%s", str, str2);
            this.f87720d.m(str, str2);
            G0();
        }
    }

    public void f2(boolean z16) {
        zh1.x xVar;
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || (xVar = this.f87724h) == null) {
            return;
        }
        xVar.J(ballInfo, z16);
    }

    @Override // zh1.t
    public void g0() {
        G0();
    }

    public boolean q1() {
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            return xVar.f0(this.f87720d);
        }
        return false;
    }

    public final boolean r1() {
        return t1() && !this.f87722f;
    }

    public final boolean s1(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if ("".equals(str) && "".equals(str2)) {
            return true;
        }
        return (x8.K0(str) || x8.K0(str2) || !str.equals(str2)) ? false : true;
    }

    public boolean t1() {
        return this instanceof com.tencent.mm.plugin.choosemsgfile.ui.b0;
    }

    public boolean u1() {
        return t1();
    }

    public final void w1() {
        this.f87722f = true;
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.N();
        }
    }

    @Override // zh1.t
    public void x(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "gamelog.restart,create()", null);
        this.f87720d = new BallInfo(i16, str, null);
        this.f87721e = i16;
        BallInfo ballInfoY1 = y1();
        if (ballInfoY1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "replaceCurrentBallIfNeed, replace current ball", null);
            this.f87720d = ballInfoY1;
        }
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.f(this.f87720d, this.f87726m);
        }
        this.f87723g = B1();
    }

    public final String x1() {
        ((vt.i0) ((wt.f0) bv4.n0.c(wt.f0.class))).getClass();
        int i16 = rg0.m.i();
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallFeatureService", "accountDataKey:%s", "float_ball_storage");
            return "float_ball_storage";
        }
        String str = (i16 & KeyboardMap.kValueMask) + "#float_ball_storage";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallFeatureService", "accountDataKey:%s", str);
        return str;
    }

    public BallInfo y1() {
        return z1();
    }

    public BallInfo z1() {
        BallInfo ballInfo = this.f87720d;
        BallInfo ballInfoC = null;
        if (ballInfo != null) {
            String strS = com.tencent.mm.sdk.platformtools.r4.H(x1()).s(ballInfo.e());
            if (!x8.K0(strS)) {
                try {
                    ballInfoC = BallInfo.c(new JSONObject(strS));
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallHelper", e16, "getCurrentBallFromMMKV:%s", this.f87720d);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "getCurrentBallFromMMKV, data:%s, ballInfo:%s", strS, ballInfoC);
                return ballInfoC;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallHelper", "getCurrentBallFromMMKV, no saved data", null);
        }
        return null;
    }
}
