package b94;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.oc0;
import urgen.ur_0025.UR_87ED;

/* loaded from: classes9.dex */
public class f5 extends BaseProxyObject implements d5 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f13461d = 0;

    static {
        new e5(null);
    }

    public void g0(byte[] imageData, oc0 imageInfo, di5.l lVar) {
        v0 v0Var;
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(imageInfo, "imageInfo");
        byte[] byteArray = imageInfo.toByteArray();
        if (lVar == null) {
            v0Var = null;
        } else {
            v0 v0Var2 = new v0();
            v0Var2.f13526p = lVar;
            v0Var = v0Var2;
        }
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_87ED.UR_726D(cppPointer, imageData, byteArray, v0Var);
    }
}
