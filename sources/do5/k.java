package do5;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.ad0;
import gf5.zc0;
import urgen.ur_2BA9.UR_71EB;

/* loaded from: classes9.dex */
public class k extends BaseProxyObject implements j {
    public zc0[] g0(String[] idList) {
        kotlin.jvm.internal.o.g(idList, "idList");
        byte[][] bArrUR_B857 = UR_71EB.UR_B857(getCppPointer(), idList);
        int length = bArrUR_B857.length;
        zc0[] zc0VarArr = new zc0[length];
        for (int i16 = 0; i16 < length; i16++) {
            zc0VarArr[i16] = new zc0();
        }
        y.c(bArrUR_B857, zc0VarArr);
        return zc0VarArr;
    }

    public ad0 j0() {
        return (ad0) y.d(UR_71EB.UR_72C6(getCppPointer()), new ad0());
    }
}
