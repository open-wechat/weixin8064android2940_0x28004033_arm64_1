package fq3;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.ac;
import rg0.j1;

/* loaded from: classes9.dex */
public class i0 implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        ((eq3.h0) n0.c(eq3.h0.class)).getClass();
        j1.b().c();
        ((eq3.h0) n0.c(eq3.h0.class)).getClass();
        j1.b().c();
        String strG = yy0.j1.g(p0Var.f66635a.f395287h);
        if (x8.K0(strG)) {
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (x8.O((String) mapC.get(".sysmsg.shake.$type"), 0) != 1) {
            return;
        }
        eq3.t tVar = new eq3.t();
        int iO = x8.O((String) mapC.get(".sysmsg.shake.shaketv.msgtype"), 0);
        if (iO != 0) {
            m2.s("MicroMsg.ShakeMsgMgr", "Unknown subType:" + iO, null);
            return;
        }
        tVar.field_type = 1;
        tVar.field_subtype = iO;
        tVar.field_svrid = p0Var.f66635a.f395294r;
        tVar.field_createtime = x8.i1();
        tVar.field_tag = (String) mapC.get(".sysmsg.shake.shaketv.jumpurl");
        tVar.field_status = 0;
        tVar.field_title = (String) mapC.get(".sysmsg.shake.shaketv.title");
        tVar.field_thumburl = (String) mapC.get(".sysmsg.shake.shaketv.iconurl");
        tVar.field_desc = (String) mapC.get(".sysmsg.shake.shaketv.desc");
        String str = (String) mapC.get(".sysmsg.shake.shaketv.pid");
        if (str == null) {
            str = "";
        }
        tVar.field_reserved1 = str;
        eq3.h0.sa().insert(tVar);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
