package n53;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.ew;
import gf5.po;
import urgen.ur_54A4.UR_9932;

/* loaded from: classes2.dex */
public class b extends BaseProxyObject implements a {
    @Override // n53.a
    public String h1() {
        return UR_9932.UR_0A4A(getCppPointer());
    }

    @Override // n53.a
    public void r(po poVar, ew ewVar, di5.l onSuccess, di5.p onFail) {
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onFail, "onFail");
        byte[] byteArray = poVar != null ? poVar.toByteArray() : null;
        byte[] byteArray2 = ewVar != null ? ewVar.toByteArray() : null;
        q qVar = new q();
        qVar.f308984g = onSuccess;
        q qVar2 = new q();
        qVar2.f308983f = onFail;
        UR_9932.UR_B3AC(getCppPointer(), byteArray, byteArray2, qVar, qVar2);
    }
}
