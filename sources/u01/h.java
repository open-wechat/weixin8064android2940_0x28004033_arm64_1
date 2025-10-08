package u01;

import com.tencent.unit_rc.BaseProxyObject;
import urgen.ur_C563.UR_A086;

/* loaded from: classes12.dex */
public class h extends BaseProxyObject implements f {
    public void g0(String action, String[] paramsKeys, String[] paramsValues) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(paramsKeys, "paramsKeys");
        kotlin.jvm.internal.o.g(paramsValues, "paramsValues");
        UR_A086.UR_EA45(getCppPointer(), action, paramsKeys, paramsValues);
    }
}
