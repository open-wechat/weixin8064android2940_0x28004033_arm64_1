package et1;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.a5;
import gf5.d5;
import gf5.d6;
import gf5.e6;
import gf5.i6;
import gf5.z4;
import urgen.ur_E2DE.UR_5A77;

/* loaded from: classes12.dex */
public class c0 extends BaseProxyObject implements b0 {
    @Override // et1.b0
    public void J(d5 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_D64E(cppPointer, byteArray);
    }

    @Override // et1.b0
    public void S0(e6 type, d6 info) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(info, "info");
        byte[] byteArray = info.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_F4A0(cppPointer, type.f239537d, byteArray);
    }

    @Override // et1.b0
    public void Void_ListString(String[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_427B(getCppPointer(), result);
    }

    @Override // et1.b0
    public void a(boolean z16) {
        UR_5A77.UR_CF4D(getCppPointer(), z16);
    }

    @Override // et1.b0
    public void o1(z4 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_9892(cppPointer, byteArray);
    }

    @Override // et1.b0
    public void t0(i6 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_8E85(cppPointer, byteArray);
    }

    @Override // et1.b0
    public void x0(a5 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_D10F(cppPointer, byteArray);
    }
}
