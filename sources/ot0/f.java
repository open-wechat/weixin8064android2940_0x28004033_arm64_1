package ot0;

import android.content.Intent;
import com.tencent.mm.modelbase.i1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.mm.storage.r2;
import wq4.b4;
import wq4.oh5;
import yy0.j1;

/* loaded from: classes7.dex */
public class f implements i1 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(r0 r0Var) {
    }

    @Override // com.tencent.mm.modelbase.t0
    public q0 v5(p0 p0Var) {
        oh5 oh5Var;
        d dVar;
        b4 b4Var = p0Var.f66635a;
        if (b4Var == null || (oh5Var = b4Var.f395287h) == null) {
            m2.f("MicroMsg.abtest.AbTestMsgExtension", "[Abtest] AbTestMsgExtension failed, invalid cmdAM", null);
            return null;
        }
        String strG = j1.g(oh5Var);
        rg0.j1.u().d().w(328193, strG);
        e eVarAa = v.aa();
        eVarAa.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            eVarAa.b(strG);
            String str = (String) rg0.j1.u().d().l(328197, null);
            if (x8.K0(str) || ((dVar = eVarAa.f322199a) != null && !str.equals(dVar.f322197a))) {
                rg0.j1.u().d().w(328197, eVarAa.f322199a.f322197a);
                r2 r2VarD = rg0.j1.u().d();
                Boolean bool = Boolean.FALSE;
                r2VarD.w(328195, bool);
                rg0.j1.u().d().w(328194, bool);
                rg0.j1.u().d().w(328196, bool);
                m2.j("MicroMsg.abtest.AbTestManager", "[cpan] new case id or new case id , reset click value.", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.abtest.AbTestManager", "[Abtest] updateAbTestCase exception:%s", e16.toString());
        }
        m2.j("MicroMsg.abtest.AbTestManager", "[Abtest] update use time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        if (v.aa().a()) {
            String str2 = v.aa().f322199a.f322197a;
            m2.j("MicroMsg.abtest.AbTestReportHelper", "[Abtest] startAbTestCase: start abtest click stream", null);
            String str3 = "TestCaseID:" + str2;
            m2.j("MicroMsg.abtest.AbTestReportHelper", "[AbTest] reportAbTestClickStreamBroadcast:%s", str3);
            if (v.aa().a()) {
                Intent intent = new Intent();
                intent.setAction("com.tencent.mm.ui.ACTION_ABTEST");
                intent.putExtra("content", str3);
                intent.setPackage(a3.f181961b);
                a3.f181960a.sendBroadcast(intent, y9.a());
            } else {
                m2.j("MicroMsg.abtest.AbTestReportHelper", "[AbTest] reportAbTestClickStreamBroadcast abtest faild. no test case.", null);
            }
        }
        return null;
    }
}
