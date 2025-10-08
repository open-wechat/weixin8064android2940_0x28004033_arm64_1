package do5;

import com.tencent.unit_rc.BaseProxyObject;
import urgen.ur_2BA9.UR_EA24;

/* loaded from: classes15.dex */
public class r extends BaseProxyObject implements q {
    @Override // do5.q
    public void e(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        UR_EA24.UR_4D3C(getCppPointer(), context, i16, msg);
    }

    @Override // do5.q
    public void m(long j16, long j17, long j18) {
        UR_EA24.UR_8654(getCppPointer(), j16, j17, j18);
    }
}
