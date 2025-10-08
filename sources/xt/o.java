package xt;

import com.tencent.mm.sdk.platformtools.m2;
import yt.u2;

@cv4.b
/* loaded from: classes7.dex */
public class o extends bv4.w implements u2 {
    public boolean aa(String str) {
        vj.o oVarB = bu0.z.b(str);
        if (oVarB == null) {
            m2.e("MicroMsg.BizInfoStorageLogicService", "bizInfo is null", null);
            return false;
        }
        vj.n nVarK0 = oVarB.K0(false);
        if (nVarK0 != null && nVarK0.e() != null && nVarK0.e().a()) {
            return true;
        }
        m2.e("MicroMsg.BizInfoStorageLogicService", "this is not hardware biz", null);
        return false;
    }

    public boolean da(String str) {
        vj.n nVarK0;
        vj.f fVarE;
        vj.o oVarB = bu0.z.b(str);
        return (oVarB == null || (nVarK0 = oVarB.K0(false)) == null || (fVarE = nVarK0.e()) == null || !fVarE.a() || fVarE.f383037c != 1) ? false : true;
    }
}
