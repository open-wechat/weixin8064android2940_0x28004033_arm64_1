package do5;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.fc0;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;
import urgen.ur_2BA9.UR_12FB;

/* loaded from: classes9.dex */
public class p extends BaseProxyObject implements o {
    @Override // do5.o
    public void F0(hc0 hc0Var, kc0 state, ic0 event, jc0 jc0Var) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(event, "event");
        UR_12FB.UR_B1C5(getCppPointer(), hc0Var != null ? hc0Var.toByteArray() : null, state.f241619d, event.f240976d, jc0Var != null ? jc0Var.toByteArray() : null);
    }

    @Override // do5.o
    public void L0(a aVar, a aVar2) {
        UR_12FB.UR_D5C6(getCppPointer(), aVar, aVar2);
    }

    @Override // do5.o
    public void R() {
        UR_12FB.UR_B39A(getCppPointer());
    }

    @Override // do5.o
    public void R0(hc0 hc0Var) {
        UR_12FB.UR_35FF(getCppPointer(), hc0Var != null ? hc0Var.toByteArray() : null);
    }

    @Override // do5.o
    public void g1(int i16, a aVar, hc0 hc0Var, int i17) {
        UR_12FB.UR_227C(getCppPointer(), i16, aVar, hc0Var != null ? hc0Var.toByteArray() : null, i17);
    }

    @Override // do5.o
    public void l1(byte[] context, fc0 event, byte[] info) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(info, "info");
        UR_12FB.UR_B16F(getCppPointer(), context, event.f239947d, info);
    }
}
