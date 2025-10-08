package a31;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import fs2.t;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import tv0.x;
import xr.w1;
import yr.x3;

/* loaded from: classes9.dex */
public class o extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 144;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        w wVar = (w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        eVar.f233052g = String.valueOf(wVar.hashCode());
        eVar.f233048c = 19;
        AppBrandRecentTaskInfo appBrandRecentTaskInfoAa = ((w1) ((x3) n0.c(x3.class))).aa(wVar.f233145e);
        if (appBrandRecentTaskInfoAa == null) {
            return eVar;
        }
        eVar.f233055j = appBrandRecentTaskInfoAa.f71948w;
        return eVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g o(int i16, is2.i iVar) {
        int i17 = (i16 - iVar.f272329a) - 1;
        js2.g gVarP = (i17 >= iVar.f272334f.size() || i17 < 0) ? null : p(393216, i16, (w) iVar.f272334f.get(i17), iVar);
        if (gVarP != null) {
            gVarP.f283912j = i17 + 1;
            if (i17 == iVar.f272334f.size() - 1) {
                gVarP.f283906d = false;
            }
        }
        return gVarP;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, w wVar, is2.i iVar) {
        k kVar = new k(i17);
        kVar.f894r = wVar;
        kVar.f283907e = iVar.f272335g;
        kVar.l(wVar.f233142b, wVar.f233143c);
        return kVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        t tVar = new t();
        tVar.f233111c = this.f129688h;
        tVar.f233120l = hs2.d.f264701d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        tVar.f233118j = hashSet;
        return ((d0) ((z) n0.c(z.class))).ob(7, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(u uVar, HashSet hashSet) {
        List list = uVar.f233130e;
        if (list != null && !list.isEmpty()) {
            x xVar = new x();
            String strReplaceAll = this.f129688h;
            if (strReplaceAll != null) {
                strReplaceAll = strReplaceAll.replaceAll(",", " ");
            }
            xVar.a("20KeyWordId", strReplaceAll + ",");
            xVar.a("21ViewType", "1,");
            xVar.a("22OpType", "1,");
            xVar.a("23ResultCount", list.size() + ",");
            xVar.a("24ClickPos", ",");
            xVar.a("25ClickAppUserName", ",");
            m2.j("MicroMsg.FTSWeAppUIUnit", "report oreh LocalSearchWeApp(13963), %s", xVar.c());
            g0.INSTANCE.c(13963, xVar);
        }
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            iVar.f272333e = -13;
            List list2 = uVar.f233130e;
            iVar.f272334f = list2;
            iVar.f272335g = uVar.f233129d;
            if (list2.size() > 1) {
                iVar.f272332d = true;
                iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 1));
            }
            this.f129690m.add(iVar);
        }
    }
}
