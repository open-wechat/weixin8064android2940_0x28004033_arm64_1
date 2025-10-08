package et1;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.q5;
import urgen.ur_E2DE.UR_0D25;

/* loaded from: classes7.dex */
public class c extends BaseProxyObject implements a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f223812d = 0;

    static {
        new b(null);
    }

    public void g0(q5 cgiPreloadInfo) {
        kotlin.jvm.internal.o.g(cgiPreloadInfo, "cgiPreloadInfo");
        byte[] byteArray = cgiPreloadInfo.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_0D25.UR_B23A(cppPointer, byteArray);
    }
}
