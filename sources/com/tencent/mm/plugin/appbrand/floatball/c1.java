package com.tencent.mm.plugin.appbrand.floatball;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import gl.d4;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes8.dex */
public class c1 extends m4 {
    public volatile boolean A;
    public volatile boolean B;
    public boolean C;
    public Surface D;
    public final boolean E;
    public boolean F;
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.u0 G;

    /* renamed from: v */
    public final String f73645v;

    /* renamed from: w */
    public final k6 f73646w;

    /* renamed from: x */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.v0 f73647x;

    /* renamed from: y */
    public h81.f f73648y;

    /* renamed from: z */
    public h81.e f73649z;

    public c1(wh1.w wVar, k6 k6Var) {
        super(wVar);
        String str = "MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper#" + hashCode();
        this.f73645v = str;
        this.f73649z = null;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = null;
        this.F = false;
        this.G = new r0(this);
        this.f73646w = k6Var;
        m2.j(str, "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        this.E = fa1.b.a();
        this.f73647x = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
        A2();
    }

    public static void w2(c1 c1Var) {
        BallInfo ballInfo;
        c1Var.getClass();
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(c1Var.f87776n.getActivity());
        if (!zYa) {
            m2.e("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "not has float ball perm", null);
        }
        if (c1Var.B1() || c1Var.A) {
            m2.j(c1Var.f73645v, "onSendBackgroundRunningOperation, add audio of video background play state to float ball", null);
            wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
            int i16 = c1Var.f87720d.H;
            ((vt.p0) k0Var).getClass();
            Boolean bool = ji1.w.f280213a;
            c1Var.d2(i16 | 18432);
            if (!c1Var.B && zYa) {
                c1Var.B2();
            }
            c1Var.c2(true);
            return;
        }
        m2.j(c1Var.f73645v, "onSendBackgroundRunningOperation, add passive audio of video background play float ball", null);
        c1Var.b2(c1Var.y2());
        c1Var.c2(true);
        c1Var.Z1(false);
        wt.k0 k0Var2 = (wt.k0) bv4.n0.c(wt.k0.class);
        int i17 = c1Var.f87720d.H;
        ((vt.p0) k0Var2).getClass();
        Boolean bool2 = ji1.w.f280213a;
        c1Var.d2(i17 | 18432);
        if (c1Var.E && (ballInfo = c1Var.f87720d) != null) {
            BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
            ballButtonInfo.f87665o = !c1Var.F;
            c1Var.W1(ballButtonInfo);
        }
        c1Var.A1().f87673f = 13;
        c1Var.G0();
        zh1.x xVar = c1Var.f87724h;
        if (xVar != null) {
            xVar.k(c1Var.f87720d, new x0(c1Var, zYa));
        }
        c1Var.A = true;
    }

    public static void x2(c1 c1Var, boolean z16) {
        String str = c1Var.f73645v;
        m2.j(str, "ignoreRuntimeResumePauseOnce", null);
        h81.f fVar = (h81.f) c1Var.f73646w.Y(h81.f.class);
        if (fVar == null) {
            m2.s(str, "ignoreRuntimeResumePauseOnce, audioOfVideoBackgroundPlayManager is null", null);
        } else {
            fVar.k(!z16);
        }
    }

    public static void z2(BallInfo ballInfo) {
        b5 b5Var;
        if (ballInfo == null || ballInfo.f87634d != 40) {
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "handleBallInfoClicked, appbrand voip float ball", null);
        String string = ballInfo.G.getString("appId");
        String string2 = ballInfo.G.getString(d4.COL_USERNAME);
        int i16 = ballInfo.G.getInt("versionType");
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1131;
        if ((x8.K0(string2) && x8.K0(string)) || (b5Var = (b5) bv4.n0.c(b5.class)) == null) {
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "openAppBrand, launch:%s#%s", string, Integer.valueOf(i16));
        ((oc) b5Var).Fa(a3.f181960a, string2, string, i16, -1, null, appBrandStatObject);
    }

    public final void A2() {
        h81.f fVar = (h81.f) this.f73646w.Y(h81.f.class);
        if (fVar == null) {
            m2.e("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "find AppBrandRuntimeAudioOfVideoBackgroundPlayManager fail", null);
            return;
        }
        this.f73648y = fVar;
        a1 a1Var = new a1(this);
        this.f73649z = a1Var;
        ArrayList arrayList = fVar.f259786i;
        if (arrayList.contains(a1Var)) {
            return;
        }
        arrayList.add(a1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B2() {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper"
            java.lang.String r1 = "initViewPanelView"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            h81.f r1 = r8.f73648y
            if (r1 != 0) goto L10
            r8.A2()
            goto L1f
        L10:
            h81.e r3 = r8.f73649z
            if (r3 == 0) goto L1f
            java.util.ArrayList r1 = r1.f259786i
            boolean r4 = r1.contains(r3)
            if (r4 != 0) goto L1f
            r1.add(r3)
        L1f:
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            r3 = 1
            r1.F = r3
            r4 = 0
            r1.L = r4
            h81.f r1 = r8.f73648y
            if (r1 == 0) goto L32
            boolean r1 = r1.l()
            r8.C = r1
            goto L34
        L32:
            r8.C = r3
        L34:
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            com.tencent.mm.plugin.ball.model.BallInfo$BallButtonInfo r1 = r1.f87642o
            boolean r4 = r8.C
            r1.f87657d = r4
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r4 = "initViewPanelView isPlaying:%b"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r1)
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            com.tencent.mm.plugin.ball.model.BallInfo$BallButtonInfo r1 = r1.f87642o
            r1.f87658e = r3
            r1.f87661h = r3
            r4 = 2131100293(0x7f060285, float:1.7812963E38)
            int r5 = com.tencent.mm.sdk.platformtools.a3.a(r4)
            r1.f87660g = r5
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            com.tencent.mm.plugin.ball.model.BallInfo$BallButtonInfo r1 = r1.f87642o
            int r4 = com.tencent.mm.sdk.platformtools.a3.a(r4)
            r1.f87663m = r4
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            com.tencent.mm.plugin.ball.model.BallInfo$BallButtonInfo r1 = r1.f87642o
            r8.W1(r1)
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            com.tencent.mm.plugin.ball.model.BallInfo$BallBlurInfo r1 = r1.f87643p
            java.lang.String r4 = ""
            r1.f87654d = r4
            r8.V1(r1)
            com.tencent.mm.plugin.ball.model.BallInfo r1 = r8.f87720d
            com.tencent.mm.plugin.appbrand.floatball.z0 r4 = new com.tencent.mm.plugin.appbrand.floatball.z0
            r4.<init>(r8)
            zh1.x r5 = r8.f87724h
            if (r5 == 0) goto L84
            r5.y0(r1, r4)
        L84:
            h81.f r1 = r8.f73648y
            if (r1 == 0) goto Le6
            af.q r4 = r1.g()
            if (r4 != 0) goto L8f
            goto Lb5
        L8f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getVideoSnapshot, videoPlayer:"
            r5.<init>(r6)
            java.lang.String r6 = r4.getName()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            java.lang.Class<af.s> r5 = af.s.class
            af.r r4 = r4.i(r5)
            af.s r4 = (af.s) r4
            if (r4 != 0) goto Lb7
            java.lang.String r1 = "getVideoSnapshot, videoPlayerAddOnGetSnapshot is null"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r1, r2)
        Lb5:
            r5 = r2
            goto Lcf
        Lb7:
            android.graphics.Bitmap r5 = r4.g()
            if (r5 != 0) goto Lc2
            java.lang.String r7 = "getVideoSnapshotCached, bitmap is null"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r7, r2)
        Lc2:
            h81.c r7 = new h81.c
            r7.<init>(r1)
            r4.d(r7)
            java.lang.String r1 = "getVideoSnapshot, success"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r2)
        Lcf:
            if (r5 == 0) goto Le1
            boolean r1 = r5.isRecycled()
            if (r1 != 0) goto Le1
            h81.f r0 = r8.f73648y
            float r0 = r0.j()
            r8.G2(r5, r0)
            goto Le6
        Le1:
            java.lang.String r1 = "getVideoSnapshot bmp is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
        Le6:
            r8.B = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.floatball.c1.B2():void");
    }

    public final void C2() {
        if (this.f73647x == null) {
            return;
        }
        MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
        mMBackgroundRunningOperationParcel.f72528d = this.f73646w.f70470m;
        mMBackgroundRunningOperationParcel.f72529e = 64;
        mMBackgroundRunningOperationParcel.f72530f = 2;
        m2.j(this.f73645v, "maybeStopBackgroundPlayAudio, appId:%s", this.f73646w.f70470m);
        ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) this.f73647x).da(mMBackgroundRunningOperationParcel);
    }

    public final void D2(int i16) {
        com.tencent.mm.plugin.appbrand.w0 w0VarD = com.tencent.mm.plugin.appbrand.x0.d(this.f73646w.f70470m);
        String str = this.f73645v;
        m2.j(str, "onRuntimeBackground, type: " + w0VarD, null);
        h81.f fVar = (h81.f) this.f73646w.Y(h81.f.class);
        if (fVar == null) {
            m2.s(str, "onRuntimeBackground, audioOfVideoBackgroundPlayManager is null", null);
        } else {
            fVar.t(w0VarD);
        }
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(this.f87776n.getActivity())) {
            E2(i16);
        } else {
            t.a(this.f87776n.getActivity(), 40, new u0(this, i16));
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j(this.f73645v, "onEnterPage, runtime:%s", Integer.valueOf(this.f73646w.hashCode()));
        if (z1() != null) {
            f2(false);
        }
        this.F = false;
    }

    public final void E2(int i16) {
        A1().f87677m = h2(i16);
        G0();
        com.tencent.mm.plugin.ball.ui.e0.b(this.f87776n, this.f87724h.E(), new y0(this));
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        m2.j(this.f73645v, "onExitPage, runtime:%s", Integer.valueOf(this.f73646w.hashCode()));
        if (z1() != null) {
            f2(true);
        }
    }

    public final void F2() {
        h81.e eVar;
        zh1.x xVar = this.f87724h;
        BallInfo ballInfoP0 = xVar != null ? xVar.p0(this.f87720d) : null;
        if (ballInfoP0 == null) {
            m2.j(this.f73645v, "removeBackgroundPlayAudioBall, no this float ball", null);
            wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
            int i16 = this.f87720d.H;
            ((vt.p0) k0Var).getClass();
            Boolean bool = ji1.w.f280213a;
            d2(i16 & (-18433));
        } else if (ballInfoP0.I) {
            m2.j(this.f73645v, "removeBackgroundPlayAudioBall, remove passive float ball", null);
            a0();
        } else {
            m2.s(this.f73645v, "removeBackgroundPlayAudioBall, passive is false", null);
        }
        h81.f fVar = this.f73648y;
        if (fVar != null && (eVar = this.f73649z) != null) {
            fVar.f259786i.remove(eVar);
        }
        this.A = false;
        this.B = false;
    }

    public final void G2(Bitmap bitmap, float f16) {
        ((rd5.t0) rd5.t0.f344539d).g(new q0(this, bitmap, f16));
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void I1(int i16, String str) {
        m2.j(this.f73645v, "onReceivedBallInfoAddedEvent, runtime:%s, type: %d, key: %s", Integer.valueOf(this.f73646w.hashCode()), Integer.valueOf(i16), str);
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            m2.j(this.f73645v, "onReceivedBallInfoAddedEvent, myType: %d, myKey: %s", Integer.valueOf(ballInfo.f87634d), this.f87720d.f87637g);
        }
        BallInfo ballInfo2 = this.f87720d;
        if (ballInfo2 != null && i16 == ballInfo2.f87634d && Objects.equals(str, ballInfo2.f87637g)) {
            m2.j(this.f73645v, "onReceivedBallInfoAddedEvent, myself", null);
            return;
        }
        if (6 == i16 || 18 == i16 || 9 == i16 || 17 == i16 || 40 == i16) {
            a0();
            this.A = false;
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void J1(int i16, String str, int i17, Bundle bundle) {
        m2.j(this.f73645v, "onReceivedBallInfoCallbackFunction, type:%d, key:%s, functionType:%d, isPlaying:%b", Integer.valueOf(i16), str, Integer.valueOf(i17), Boolean.valueOf(this.C));
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || i16 != ballInfo.f87634d || !Objects.equals(str, ballInfo.f87637g) || i17 == 2 || i17 != 1 || bundle == null) {
            return;
        }
        bundle.setClassLoader(Surface.class.getClassLoader());
        Surface surface = (Surface) bundle.getParcelable("surface");
        this.D = surface;
        if (surface == null || !this.C) {
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "SetPlaybackSurface", null);
        this.f73648y.u(this.D);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void L1(int i16, String str) {
        BallInfo ballInfo = this.f87720d;
        String str2 = this.f73645v;
        if (ballInfo != null) {
            m2.j(str2, "onReceivedBallInfoDeleteButtonClickEvent, myType: %d, myKey: %s", Integer.valueOf(ballInfo.f87634d), this.f87720d.f87637g);
        }
        BallInfo ballInfo2 = this.f87720d;
        if (ballInfo2 != null && i16 == ballInfo2.f87634d && Objects.equals(str, ballInfo2.f87637g)) {
            m2.j(str2, "onReceivedBallInfoDeleteButtonClickEvent, delete myself", null);
            F2();
            h81.f fVar = this.f73648y;
            if (fVar != null) {
                fVar.f();
            }
            this.C = false;
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void M1(int i16, String str) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null && i16 == ballInfo.f87634d && Objects.equals(str, ballInfo.f87637g)) {
            m2.j(this.f73645v, "onReceivedBallInfoPlayButtonClickEvent, myself", null);
            h81.f fVar = this.f73648y;
            if (fVar != null) {
                if (!this.C) {
                    fVar.x(null);
                    this.C = true;
                } else {
                    fVar.v(null);
                    if (fa1.b.a()) {
                        this.f73648y.f259792r = false;
                    }
                    this.C = false;
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void N1(int i16, String str) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null && i16 == ballInfo.f87634d && Objects.equals(str, ballInfo.f87637g)) {
            m2.j(this.f73645v, "onReceivedBallInfoPlayModeSwitchButtonClickEvent, myself, isOnlyAudioMode:" + this.F, null);
            if (!this.E || this.f73648y == null) {
                return;
            }
            this.F = !this.F;
            m2.j(this.f73645v, "update isOnlyAudioMode:" + this.F, null);
            BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
            ballButtonInfo.f87665o = this.F ^ true;
            W1(ballButtonInfo);
            String strH = this.f73648y.h();
            if (x8.K0(strH)) {
                return;
            }
            com.tencent.mm.plugin.appbrand.utils.d0.c((com.tencent.mm.plugin.appbrand.service.c0) this.f73646w.f70473p, strH, null, new w0(this));
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j(this.f73645v, "onReceivedBallInfoRemovedEvent, runtime:%s", Integer.valueOf(this.f73646w.hashCode()));
        q2();
        this.A = false;
        C2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j(this.f73645v, "onReceivedFinishWhenSwitchBallEvent, runtime:%s", Integer.valueOf(this.f73646w.hashCode()));
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void Q1() {
        if (this.f87720d != null) {
            m2.j(this.f73645v, "onReceivedPauseBallInfoEvent, myself", null);
            h81.f fVar = this.f73648y;
            if (fVar != null) {
                fVar.v(null);
                this.f73648y.f259792r = false;
                this.C = false;
            }
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j(this.f73645v, "onClose, runtime:%s", Integer.valueOf(this.f73646w.hashCode()));
        boolean z16 = false;
        if (!B1() && !this.A) {
            return false;
        }
        boolean zI = r4.G().i("has_shown_appbrand_video_tip", false);
        if (B1() && !zI) {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "onClose, should show voip tip", null);
            Activity activity = this.f87776n.getActivity();
            s0 s0Var = new s0(this, i16);
            r1 r1Var = new r1(activity);
            r1Var.g(activity.getString(R.string.a5l));
            r1Var.m(R.string.a5m);
            r1Var.l(new t0(this, s0Var));
            r1Var.o();
        } else {
            D2(i16);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j(this.f73645v, "onDestroy, runtime:%s", Integer.valueOf(this.f73646w.hashCode()));
        super.r2();
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73647x;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).fa(this.G);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j(this.f73645v, "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(3);
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73647x;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).aa(this.G);
        }
    }

    public final String y2() {
        k6 k6Var = this.f73646w;
        h81.f fVar = (h81.f) k6Var.Y(h81.f.class);
        String strI = fVar != null ? fVar.i() : null;
        return x8.K0(strI) ? k6Var.a0().f72849e : strI;
    }
}
