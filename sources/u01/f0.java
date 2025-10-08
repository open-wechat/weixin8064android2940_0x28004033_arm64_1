package u01;

import com.tencent.unit_rc.BaseProxyObject;
import urgen.ur_C563.UR_30EB;

/* loaded from: classes9.dex */
public class f0 extends BaseProxyObject implements e0 {

    /* renamed from: d */
    public static final /* synthetic */ int f368712d = 0;

    @Override // u01.e0
    public void A0(g0 g0Var, di5.l lVar) {
        a0 a0Var;
        if (lVar == null) {
            a0Var = null;
        } else {
            a0 a0Var2 = new a0();
            a0Var2.f368706d = lVar;
            a0Var = a0Var2;
        }
        UR_30EB.UR_F12B(getCppPointer(), g0Var, a0Var);
    }

    @Override // u01.e0
    public String i() {
        return UR_30EB.UR_907B(getCppPointer());
    }
}
