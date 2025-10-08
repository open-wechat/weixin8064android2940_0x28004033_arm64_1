package jp3;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.text.SimpleDateFormat;
import java.util.Map;
import nt0.ac;
import tq4.lf;
import yy0.j1;

/* loaded from: classes7.dex */
public class a implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        long time;
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("MicroMsg.CrowdTestListener", "onReceiveMsg, crowdtest msgContent is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            return;
        }
        int iO = x8.O((String) mapC.get(".sysmsg.crowdtest.$clientversion"), 0);
        if (iO <= lf.f366626g) {
            return;
        }
        try {
            time = new SimpleDateFormat("yyyy-MM-dd").parse((String) mapC.get(".sysmsg.crowdtest.apply.$expire")).getTime();
        } catch (Exception unused) {
            time = 0;
        }
        if (time < System.currentTimeMillis()) {
            hp3.j.aa();
            return;
        }
        String str = (String) mapC.get(".sysmsg.crowdtest.apply.link");
        String str2 = (String) mapC.get(".sysmsg.crowdtest.feedback.link");
        rg0.j1.u().d().x(y2.USERINFO_CROWDTEST_CLIENT_VERSION_INT, Integer.valueOf(iO));
        rg0.j1.u().d().x(y2.USERINFO_CROWDTEST_APPLY_EXPIRE_LONG, Long.valueOf(time));
        rg0.j1.u().d().x(y2.USERINFO_CROWDTEST_APPLY_LINK_STRING, str);
        rg0.j1.u().d().x(y2.USERINFO_CROWDTEST_FEEDBACK_LINK_STRING, str2);
        int iO2 = x8.O((String) mapC.get(".sysmsg.crowdtest.apply.reddotlevel"), 0);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a.g().p(262157, iO2 >= 1);
        if (iO2 < 3) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262157, 266261);
        }
        if (iO2 < 2) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262157, 266262);
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
