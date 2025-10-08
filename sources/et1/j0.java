package et1;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.BaseProxyObject;
import java.util.ArrayList;
import urgen.ur_E2DE.UR_E8BB;

/* loaded from: classes7.dex */
public class j0 extends BaseProxyObject implements i0 {
    @Override // et1.i0
    public String[] M() {
        return UR_E8BB.UR_B227(getCppPointer());
    }

    @Override // et1.i0
    public String[] M0() {
        return UR_E8BB.UR_D878(getCppPointer());
    }

    @Override // et1.i0
    public r[] d1() {
        BaseObjectDef[] baseObjectDefArrUR_2D11 = UR_E8BB.UR_2D11(getCppPointer());
        ArrayList arrayList = new ArrayList(baseObjectDefArrUR_2D11.length);
        for (BaseObjectDef baseObjectDef : baseObjectDefArrUR_2D11) {
            arrayList.add((r) baseObjectDef);
        }
        return (r[]) arrayList.toArray(new r[0]);
    }
}
