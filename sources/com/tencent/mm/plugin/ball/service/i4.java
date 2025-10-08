package com.tencent.mm.plugin.ball.service;

import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallSizeAndPosInfo;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.List;
import java.util.Set;

/* loaded from: classes13.dex */
public class i4 implements zh1.x {

    /* renamed from: a, reason: collision with root package name */
    public static i4 f87747a;

    @Override // zh1.x
    public void A(View view) {
    }

    @Override // zh1.x
    public void A0(zh1.b0 b0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "removeFloatBallInfoChangedListener not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public Point B(int i16, int i17, int i18, Point point) {
        return (Point) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new FloatBallServiceProxy$GetFloatBallPositionForAnimationParcel(i16, i17, i18, point), r2.class);
    }

    @Override // zh1.x
    public void B0(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), q3.class, new n1(this));
    }

    @Override // zh1.x
    public void C(long j16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "markEnterChattingUI not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void D(BallInfo ballInfo, AnimatorListenerAdapter animatorListenerAdapter) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "switchVoipVoice not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public Point E() {
        return (Point) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, n2.class);
    }

    @Override // zh1.x
    public void F(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "showOtherContentView not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public long G() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "getEnterChattingUITimestamp not implemented in non-MM process", null);
        return 0L;
    }

    @Override // zh1.x
    public int H() {
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, o2.class);
        if (iPCInteger != null) {
            return iPCInteger.f64404d;
        }
        zh1.k[] kVarArr = zh1.k.f444802d;
        return -1;
    }

    @Override // zh1.x
    public void I(int i16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCInteger(i16), p3.class, new x0(this));
    }

    @Override // zh1.x
    public void J(BallInfo ballInfo, boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new FloatBallServiceProxy$UpdateBallVisibilityParcel(z16, ballInfo), e4.class, new i1(this));
    }

    @Override // zh1.x
    public Point K() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "getCurrentCustomBallSize not implemented in non-MM process", null);
        return null;
    }

    @Override // zh1.x
    public void L(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "markNeedProcessFloatViewLayoutParamsFlag not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void M(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), e3.class, new v1(this));
    }

    @Override // zh1.x
    public void N() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, d2.class, new v0(this));
    }

    @Override // zh1.x
    public Point O(int i16, Point point) {
        return (Point) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new FloatBallServiceProxy$GetFloatBallPositionForAnimationParcel(-1, i16, 0, point), r2.class);
    }

    @Override // zh1.x
    public void P(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, m3.class, new s0(this));
    }

    @Override // zh1.x
    public void Q(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, c4.class, new r0(this));
    }

    @Override // zh1.x
    public void R(long j16, zh1.v vVar) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCLong(j16), a2.class, new w0(this, vVar));
    }

    @Override // zh1.x
    public void S(float f16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "updateFloatBallViewAlpha not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void T(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "markForceHideAllFloatBall not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public boolean U() {
        return ji1.u.f280201a.a();
    }

    @Override // zh1.x
    public void V() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, k3.class, new m0(this));
    }

    @Override // zh1.x
    public void W(BallInfo ballInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallServiceProxy", "updateCustomViewInMMProcess", null);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, f4.class, new p1(this));
    }

    @Override // zh1.x
    public boolean X() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "hasCustomViewShowing not implemented in non-MM process", null);
        return false;
    }

    @Override // zh1.x
    public void Y() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, j2.class, new k0(this));
    }

    @Override // zh1.x
    public boolean Z() {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, z2.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // zh1.x
    public void a() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, j3.class, new u1(this));
    }

    @Override // zh1.x
    public void a0(int i16, zh1.c0 c0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "addFloatBallInfoEventListener not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void b(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, a4.class, new j1(this));
    }

    @Override // zh1.x
    public void b0(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, e2.class, new y0(this));
    }

    @Override // zh1.x
    public void c(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, y3.class, new k1(this));
    }

    @Override // zh1.x
    public void c0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "addFloatBallViewLayoutParamsFlag not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void d(zh1.g0 g0Var) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, l2.class, new n0(this, g0Var));
    }

    @Override // zh1.x
    public void d0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "setAnimatingPageAnimation not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void e(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), t2.class, new q1(this));
    }

    @Override // zh1.x
    public void e0() {
    }

    @Override // zh1.x
    public void f(BallInfo ballInfo, ResultReceiver resultReceiver) {
        Boolean bool = ji1.w.f280213a;
        Parcel parcelObtain = Parcel.obtain();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new FloatBallServiceProxy$FloatBallInfoEventReceiverParcel(ballInfo, resultReceiver2), l3.class, new d1(this));
    }

    @Override // zh1.x
    public boolean f0(BallInfo ballInfo) {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, ballInfo, c2.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // zh1.x
    public void g(int i16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCInteger(i16), s3.class, new m1(this));
    }

    @Override // zh1.x
    public void g0(int i16, ji1.i0 i0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "addFloatBallPermissionCheckCallback not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void h(BallInfo ballInfo) {
        if (ballInfo == null) {
            return;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, y1.class, new g1(this));
    }

    @Override // zh1.x
    public void h0(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, g2.class, new b1(this));
    }

    @Override // zh1.x
    public void i(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, h2.class, new c1(this));
    }

    @Override // zh1.x
    public void i0() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, i3.class, new t1(this));
    }

    @Override // zh1.x
    public boolean j() {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, c3.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // zh1.x
    public void j0(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, d3.class, new t0(this));
    }

    @Override // zh1.x
    public void k(BallInfo ballInfo, zh1.c0 c0Var) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, x1.class, new p0(this, c0Var, ballInfo));
    }

    @Override // zh1.x
    public List k0() {
        return null;
    }

    @Override // zh1.x
    public void l(BallInfo ballInfo, float f16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new FloatBallServiceProxy$SetFloatBallAlphaParcel(f16, ballInfo), v3.class, new h1(this));
    }

    @Override // zh1.x
    public boolean l0() {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, h3.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // zh1.x
    public void m(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, n3.class, new f1(this));
    }

    @Override // zh1.x
    public void m0() {
    }

    @Override // zh1.x
    public void n(int i16, int i17, boolean z16, long j16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new FloatBallServiceProxy$IPCKeyBoardChangedInfo(i16, i17, z16, j16), g4.class, new l0(this));
    }

    @Override // zh1.x
    public void n0(int i16, zh1.c0 c0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "removeFloatBallInfoEventListener not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void o(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), u2.class, new s1(this));
    }

    @Override // zh1.x
    public void o0() {
    }

    @Override // zh1.x
    public void p() {
    }

    @Override // zh1.x
    public BallInfo p0(BallInfo ballInfo) {
        return (BallInfo) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, ballInfo, m2.class);
    }

    @Override // zh1.x
    public void q(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "showCustomBallView not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void q0(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), t3.class, new l1(this));
    }

    @Override // zh1.x
    public BallSizeAndPosInfo r(BallInfo ballInfo) {
        return (BallSizeAndPosInfo) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, ballInfo, p2.class);
    }

    @Override // zh1.x
    public void r0(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), f3.class, new u0(this));
    }

    @Override // zh1.x
    public void s(zh1.b0 b0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "addFloatBallInfoChangedListener not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void s0(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, f2.class, new a1(this));
    }

    @Override // zh1.x
    public void t(int i16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "removeFloatBallViewLayoutParamsFlag not implemented in non-MM process", null);
    }

    @Override // zh1.x
    public void t0(BallInfo ballInfo, boolean z16) {
    }

    @Override // zh1.x
    public boolean u(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "updateContentBallVisibilityByPosition not implemented in non-MM process", null);
        return false;
    }

    @Override // zh1.x
    public Set u0() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "getFloatBallViewListeners not implemented in non-MM process", null);
        return null;
    }

    @Override // zh1.x
    public void v(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, x1.class, new o0(this));
    }

    @Override // zh1.x
    public boolean v0() {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, b3.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // zh1.x
    public boolean w(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallServiceProxy", "updateBallVisibilityByPosition not implemented in non-MM process", null);
        return false;
    }

    @Override // zh1.x
    public void w0(BallInfo ballInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, i2.class, new z0(this));
    }

    @Override // zh1.x
    public void x(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), r3.class, new r1(this));
    }

    @Override // zh1.x
    public void x0(BallInfo info, Bitmap bitmap) {
        g gVar = g.f87734a;
        kotlin.jvm.internal.o.g(info, "info");
        gVar.c(bitmap, gVar.b(info));
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, info, b4.class, new q0(this));
    }

    @Override // zh1.x
    public void y0(BallInfo ballInfo, zh1.w wVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallServiceProxy", "initCustomViewInMMProcess", null);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, ballInfo, x2.class, new o1(this, wVar));
    }

    @Override // zh1.x
    public void z(boolean z16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(z16), s2.class, new e1(this));
    }

    @Override // zh1.x
    public void z0() {
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, o3.class);
    }
}
