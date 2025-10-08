package bk1;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.sv3;

/* loaded from: classes8.dex */
public abstract class l {
    public static sv3 a() {
        try {
            j1.i();
            String str = (String) j1.u().d().l(67591, null);
            if (str == null) {
                m2.j("MicroMsg.BrandService.BrandServiceLogic", "lbs location is null, lbsContent is null!", null);
                return null;
            }
            sv3 sv3Var = new sv3();
            String[] strArrSplit = str.split(",");
            sv3Var.f410224f = Integer.valueOf(strArrSplit[0]).intValue();
            sv3Var.f410227i = Integer.valueOf(strArrSplit[1]).intValue();
            sv3Var.f410223e = Integer.valueOf(strArrSplit[2]).intValue() / 1000000.0f;
            sv3Var.f410222d = Integer.valueOf(strArrSplit[3]).intValue() / 1000000.0f;
            m2.j("MicroMsg.BrandService.BrandServiceLogic", "lbs location is not null, %f, %f", Float.valueOf(sv3Var.f410223e), Float.valueOf(sv3Var.f410222d));
            return sv3Var;
        } catch (Exception e16) {
            m2.j("MicroMsg.BrandService.BrandServiceLogic", "lbs location is null, reason %s", e16.getMessage());
            return null;
        }
    }
}
