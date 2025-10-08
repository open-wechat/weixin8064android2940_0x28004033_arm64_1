package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;

/* loaded from: classes8.dex */
public class d extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public final String f73650v;

    /* renamed from: w, reason: collision with root package name */
    public final k6 f73651w;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.v0 f73652x;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f73653y;

    /* renamed from: z, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.u0 f73654z;

    public d(wh1.w wVar, k6 k6Var) {
        super(wVar);
        String str = "MicroMsg.AppBrand.AppBrandAudioOfVideoBackgroundPlayFloatBallHelper#" + hashCode();
        this.f73650v = str;
        this.f73653y = false;
        this.f73654z = new a(this);
        this.f73651w = k6Var;
        m2.j(str, "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        this.f73652x = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
    }

    public static void w2(d dVar, boolean z16) {
        String str = dVar.f73650v;
        m2.j(str, "ignoreRuntimeResumePauseOnce", null);
        h81.f fVar = (h81.f) dVar.f73651w.Y(h81.f.class);
        if (fVar == null) {
            m2.s(str, "ignoreRuntimeResumePauseOnce, audioOfVideoBackgroundPlayManager is null", null);
        } else {
            fVar.k(!z16);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j(this.f73650v, "onEnterPage, runtime:%s", Integer.valueOf(this.f73651w.hashCode()));
        if (z1() != null) {
            f2(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        m2.j(this.f73650v, "onExitPage, runtime:%s", Integer.valueOf(this.f73651w.hashCode()));
        if (z1() != null) {
            f2(true);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void I1(int i16, String str) {
        m2.j(this.f73650v, "onReceivedBallInfoAddedEvent, runtime:%s, type: %d, key: %s", Integer.valueOf(this.f73651w.hashCode()), Integer.valueOf(i16), str);
        BallInfo ballInfo = this.f87720d;
        if (ballInfo != null) {
            m2.j(this.f73650v, "onReceivedBallInfoAddedEvent, myType: %d, myKey: %s", Integer.valueOf(ballInfo.f87634d), this.f87720d.f87637g);
        }
        BallInfo ballInfo2 = this.f87720d;
        if (ballInfo2 != null && i16 == ballInfo2.f87634d && Objects.equals(str, ballInfo2.f87637g)) {
            m2.j(this.f73650v, "onReceivedBallInfoAddedEvent, myself", null);
            return;
        }
        if (6 == i16 || 18 == i16 || 9 == i16 || 17 == i16) {
            a0();
            this.f73653y = false;
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j(this.f73650v, "onReceivedBallInfoRemovedEvent, runtime:%s", Integer.valueOf(this.f73651w.hashCode()));
        q2();
        this.f73653y = false;
        y2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j(this.f73650v, "onReceivedFinishWhenSwitchBallEvent, runtime:%s", Integer.valueOf(this.f73651w.hashCode()));
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j(this.f73650v, "onClose, runtime:%s", Integer.valueOf(this.f73651w.hashCode()));
        com.tencent.mm.plugin.appbrand.w0 w0VarD = com.tencent.mm.plugin.appbrand.x0.d(this.f73651w.f70470m);
        String str = this.f73650v;
        m2.j(str, "onRuntimeBackground, type: " + w0VarD, null);
        h81.f fVar = (h81.f) this.f73651w.Y(h81.f.class);
        if (fVar == null) {
            m2.s(str, "onRuntimeBackground, audioOfVideoBackgroundPlayManager is null", null);
        } else {
            fVar.t(w0VarD);
        }
        if (!B1() && !this.f73653y) {
            return false;
        }
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(this.f87776n.getActivity())) {
            z2(i16);
            return true;
        }
        t.a(this.f87776n.getActivity(), 18, new b(this, i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j(this.f73650v, "onDestroy, runtime:%s", Integer.valueOf(this.f73651w.hashCode()));
        super.r2();
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73652x;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).fa(this.f73654z);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j(this.f73650v, "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(2);
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73652x;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).aa(this.f73654z);
        }
    }

    public final String x2() {
        k6 k6Var = this.f73651w;
        h81.f fVar = (h81.f) k6Var.Y(h81.f.class);
        String strI = fVar != null ? fVar.i() : null;
        return x8.K0(strI) ? k6Var.a0().f72849e : strI;
    }

    public final void y2() {
        if (this.f73652x == null) {
            return;
        }
        MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
        mMBackgroundRunningOperationParcel.f72528d = this.f73651w.f70470m;
        mMBackgroundRunningOperationParcel.f72529e = 8;
        mMBackgroundRunningOperationParcel.f72530f = 2;
        m2.j(this.f73650v, "maybeStopBackgroundPlayAudio, appId:%s", this.f73651w.f70470m);
        ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) this.f73652x).da(mMBackgroundRunningOperationParcel);
    }

    public final void z2(int i16) {
        A1().f87677m = h2(i16);
        G0();
        com.tencent.mm.plugin.ball.ui.e0.b(this.f87776n, this.f87724h.E(), new c(this));
    }
}
