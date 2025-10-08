package u01;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.vu;
import java.util.ArrayList;
import urgen.ur_C563.UR_5A77;

/* loaded from: classes9.dex */
public class n extends BaseProxyObject implements m {
    @Override // u01.m
    public void N0(gf5.g gVar) {
        UR_5A77.UR_A970(getCppPointer(), gVar != null ? gVar.toByteArray() : null);
    }

    @Override // u01.m
    public void U(gf5.k kVar) {
        UR_5A77.UR_4AC5(getCppPointer(), kVar != null ? kVar.toByteArray() : null);
    }

    @Override // u01.m
    public void Void_Empty() {
        UR_5A77.UR_3AE4(getCppPointer());
    }

    @Override // u01.m
    public void X(gf5.b0 b0Var) {
        UR_5A77.UR_D761(getCppPointer(), b0Var != null ? b0Var.toByteArray() : null);
    }

    @Override // u01.m
    public void X0(gf5.n nVar) {
        UR_5A77.UR_2307(getCppPointer(), nVar != null ? nVar.toByteArray() : null);
    }

    @Override // u01.m
    public void a(boolean z16) {
        UR_5A77.UR_CF4D(getCppPointer(), z16);
    }

    @Override // u01.m
    public void b0(gf5.m mVar) {
        UR_5A77.UR_5EBF(getCppPointer(), mVar != null ? mVar.toByteArray() : null);
    }

    @Override // u01.m
    public void b1(vu result) {
        kotlin.jvm.internal.o.g(result, "result");
        byte[] byteArray = result.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5A77.UR_7710(cppPointer, byteArray);
    }

    @Override // u01.m
    public void d(byte[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_4FFC(getCppPointer(), result);
    }

    @Override // u01.m
    public void e0(gf5.h0[] result) {
        kotlin.jvm.internal.o.g(result, "result");
        ArrayList arrayList = new ArrayList(result.length);
        int length = result.length;
        for (int i16 = 0; i16 < length; i16++) {
            gf5.h0 h0Var = result[i16];
            byte[] byteArray = h0Var != null ? h0Var.toByteArray() : null;
            if (byteArray == null) {
                byteArray = new byte[0];
            }
            arrayList.add(byteArray);
        }
        Object[] array = arrayList.toArray(new byte[0][]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        UR_5A77.UR_9743(getCppPointer(), (byte[][]) array);
    }

    @Override // u01.m
    public void e1(gf5.h0 h0Var) {
        UR_5A77.UR_DF71(getCppPointer(), h0Var != null ? h0Var.toByteArray() : null);
    }

    @Override // u01.m
    public void l(String result) {
        kotlin.jvm.internal.o.g(result, "result");
        UR_5A77.UR_2006(getCppPointer(), result);
    }
}
