package b94;

import com.tencent.unit_rc.BaseProxyObject;
import urgen.ur_0025.UR_6694;

/* loaded from: classes15.dex */
public class g2 extends BaseProxyObject implements f2 {
    @Override // b94.f2
    public boolean V0(e2 e2Var) {
        return UR_6694.UR_BB83(getCppPointer(), e2Var);
    }

    @Override // b94.f2
    public void W(i2 i2Var) {
        UR_6694.UR_5E17(getCppPointer(), i2Var);
    }

    @Override // b94.f2
    public void f1(i2 i2Var) {
        UR_6694.UR_0857(getCppPointer(), i2Var);
    }

    @Override // b94.f2
    public e2 h0() {
        return (e2) UR_6694.UR_EDB6(getCppPointer());
    }

    @Override // b94.f2
    public boolean m0(e2 e2Var) {
        return UR_6694.UR_ABE6(getCppPointer(), e2Var);
    }

    @Override // b94.f2
    public e2 u(String taskId) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        return (e2) UR_6694.UR_2B77(getCppPointer(), taskId);
    }

    @Override // b94.f2
    public e2 z0(String taskId) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        return (e2) UR_6694.UR_C464(getCppPointer(), taskId);
    }
}
