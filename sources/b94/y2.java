package b94;

import com.tencent.unit_rc.BaseProxyObject;
import urgen.ur_0025.UR_7616;

/* loaded from: classes9.dex */
public class y2 extends BaseProxyObject implements x2 {
    @Override // b94.x2
    public void Q(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        UR_7616.UR_E8AE(getCppPointer(), context, i16, msg);
    }

    @Override // b94.x2
    public void e(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        UR_7616.UR_4D3C(getCppPointer(), context, i16, msg);
    }

    @Override // b94.x2
    public void m(long j16, long j17, long j18) {
        UR_7616.UR_8654(getCppPointer(), j16, j17, j18);
    }
}
