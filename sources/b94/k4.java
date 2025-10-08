package b94;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.fc0;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;
import gf5.rb0;
import gf5.sb0;
import gf5.t00;
import urgen.ur_0025.UR_7616;
import urgen.ur_0025.UR_7DD6;
import urgen.ur_2BA9.UR_12FB;

/* loaded from: classes9.dex */
public class k4 extends BaseProxyObject implements q2, x2, i2, t3 {
    @Override // do5.o
    public void F0(hc0 hc0Var, kc0 state, ic0 event, jc0 jc0Var) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(event, "event");
        UR_12FB.UR_B1C5(getCppPointer(), hc0Var != null ? hc0Var.toByteArray() : null, state.f241619d, event.f240976d, jc0Var != null ? jc0Var.toByteArray() : null);
    }

    @Override // b94.i2
    public void I(e2 e2Var) {
        UR_7DD6.UR_B0B4(getCppPointer(), e2Var);
    }

    @Override // do5.o
    public void L0(do5.a aVar, do5.a aVar2) {
        UR_12FB.UR_D5C6(getCppPointer(), aVar, aVar2);
    }

    @Override // b94.t3
    public void P(String sessionId, float f16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
    }

    @Override // b94.x2
    public void Q(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        UR_7616.UR_E8AE(getCppPointer(), context, i16, msg);
    }

    @Override // do5.o
    public void R() {
        UR_12FB.UR_B39A(getCppPointer());
    }

    @Override // do5.o
    public void R0(hc0 hc0Var) {
        UR_12FB.UR_35FF(getCppPointer(), hc0Var != null ? hc0Var.toByteArray() : null);
    }

    @Override // b94.t3
    public void S(t00 response, long j16, byte[] extraData) {
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(extraData, "extraData");
    }

    @Override // b94.q2
    public void Z(n2 n2Var) {
    }

    @Override // b94.x2
    public void e(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        UR_7616.UR_4D3C(getCppPointer(), context, i16, msg);
    }

    @Override // do5.o
    public void g1(int i16, do5.a aVar, hc0 hc0Var, int i17) {
        UR_12FB.UR_227C(getCppPointer(), i16, aVar, hc0Var != null ? hc0Var.toByteArray() : null, i17);
    }

    @Override // do5.o
    public void l1(byte[] context, fc0 event, byte[] info) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(info, "info");
        UR_12FB.UR_B16F(getCppPointer(), context, event.f239947d, info);
    }

    @Override // b94.x2
    public void m(long j16, long j17, long j18) {
        UR_7616.UR_8654(getCppPointer(), j16, j17, j18);
    }

    @Override // b94.t3
    public void n0(rb0 event, byte[] extraData) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(extraData, "extraData");
    }

    @Override // b94.q2
    public void q0(byte[] item) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // b94.t3
    public void w(String sessionId, sb0 status) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // b94.q2
    public void y0(hc0 hc0Var, int i16, int i17, jc0 jc0Var) {
    }
}
