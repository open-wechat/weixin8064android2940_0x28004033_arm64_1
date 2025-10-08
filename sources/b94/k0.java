package b94;

import com.tencent.unit_rc.BaseProxyObject;
import com.tencent.unit_rc.ByteBuffer;
import gf5.ad0;
import gf5.dc0;
import gf5.f00;
import gf5.h00;
import gf5.jb0;
import gf5.nc0;
import gf5.ub0;
import gf5.uc0;
import gf5.w00;
import gf5.yc0;
import gf5.yz;
import gf5.zc0;
import urgen.ur_0025.UR_5A77;

/* loaded from: classes15.dex */
public class k0 extends BaseProxyObject implements j0 {
    @Override // b94.j0
    public void B(zc0[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_5740(getCppPointer(), a5.a(result));
    }

    @Override // b94.j0
    public void C(ad0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_EDC3(cppPointer, byteArray);
    }

    @Override // b94.j0
    public void C0(jb0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_0158(cppPointer, byteArray);
    }

    @Override // b94.j0
    public void E(yc0[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_58EE(getCppPointer(), a5.a(result));
    }

    @Override // b94.j0
    public void E0(z3 z3Var) {
        UR_5A77.UR_CCA0(getCppPointer(), z3Var);
    }

    @Override // b94.j0
    public void H(h00 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_65FE(cppPointer, byteArray);
    }

    @Override // b94.j0
    public void I0(boolean z16, int i16, String errorMsg, String categoryId) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        kotlin.jvm.internal.o.g(categoryId, "categoryId");
        UR_5A77.UR_F06E(getCppPointer(), z16, i16, errorMsg, categoryId);
    }

    @Override // b94.j0
    public void K(long j16) {
        UR_5A77.UR_CD67(getCppPointer(), j16);
    }

    @Override // b94.j0
    public void N(f00 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_1C59(cppPointer, byteArray);
    }

    @Override // b94.j0
    public void P0(ByteBuffer byteBuffer) {
        UR_5A77.UR_EF01(getCppPointer(), byteBuffer);
    }

    @Override // b94.j0
    public void U0(boolean z16, String errorMsg, dc0 playItem) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        kotlin.jvm.internal.o.g(playItem, "playItem");
        byte[] byteArray = playItem.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_31F6(cppPointer, z16, errorMsg, byteArray);
    }

    @Override // b94.j0
    public void Void_Empty() {
        UR_5A77.UR_3AE4(getCppPointer());
    }

    @Override // b94.j0
    public void Void_ListString(String[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_427B(getCppPointer(), result);
    }

    @Override // b94.j0
    public void Y(boolean z16, int i16, String errorMsg) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        UR_5A77.UR_604E(getCppPointer(), z16, i16, errorMsg);
    }

    @Override // b94.j0
    public void a(boolean z16) {
        UR_5A77.UR_CF4D(getCppPointer(), z16);
    }

    @Override // b94.j0
    public void d(byte[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_4FFC(getCppPointer(), result);
    }

    @Override // b94.j0
    public void f(int i16) {
        UR_5A77.UR_4A42(getCppPointer(), i16);
    }

    @Override // b94.j0
    public uc0 f0(uc0 context) {
        kotlin.jvm.internal.o.g(context, "context");
        byte[] byteArray = context.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        return (uc0) a5.d(UR_5A77.UR_7963(cppPointer, byteArray), new uc0());
    }

    @Override // b94.j0
    public void i0(nc0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_9E85(cppPointer, byteArray);
    }

    @Override // b94.j0
    public void k1(w00 w00Var) {
        UR_5A77.UR_6FC3(getCppPointer(), w00Var != null ? w00Var.toByteArray() : null);
    }

    @Override // b94.j0
    public void l(String result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_2006(getCppPointer(), result);
    }

    @Override // b94.j0
    public void p0(ub0 ub0Var) {
        UR_5A77.UR_48B2(getCppPointer(), ub0Var != null ? ub0Var.toByteArray() : null);
    }

    @Override // b94.j0
    public void s(gf5.x0 x0Var) {
        UR_5A77.UR_F6C6(getCppPointer(), x0Var != null ? x0Var.toByteArray() : null);
    }

    @Override // b94.j0
    public void z(yz result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_D8DC(cppPointer, byteArray);
    }
}
