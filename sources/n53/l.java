package n53;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.ew;
import gf5.l30;
import urgen.ur_54A4.UR_5A77;

/* loaded from: classes2.dex */
public class l extends BaseProxyObject implements k {
    @Override // n53.k
    public void D(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        UR_5A77.UR_61C6(getCppPointer(), i16, errMsg);
    }

    @Override // n53.k
    public void a(boolean z16) {
        UR_5A77.UR_CF4D(getCppPointer(), z16);
    }

    @Override // n53.k
    public void d(byte[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_4FFC(getCppPointer(), result);
    }

    @Override // n53.k
    public void f(int i16) {
        UR_5A77.UR_4A42(getCppPointer(), i16);
    }

    @Override // n53.k
    public void k0(ew result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_DA03(cppPointer, byteArray);
    }

    @Override // n53.k
    public void v(l30[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_1684(getCppPointer(), f0.a(result));
    }
}
