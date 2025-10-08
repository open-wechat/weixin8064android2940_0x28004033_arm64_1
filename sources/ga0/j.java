package ga0;

import com.tencent.mm.autogen.events.AgreeAuthorizationChangeEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import l44.e0;
import nt0.kc;
import r53.b4;
import rd5.t0;

/* loaded from: classes7.dex */
public class j implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        String str2 = (String) map.get(".sysmsg.teenagermodeagreenauthorization.guardianusername");
        String str3 = (String) map.get(".sysmsg.teenagermodeagreenauthorization.wardusername");
        String str4 = (String) map.get(".sysmsg.teenagermodeagreenauthorization.businesskey");
        int iO = x8.O((String) map.get(".sysmsg.teenagermodeagreenauthorization.businesstype"), 0);
        long jU = x8.U((String) map.get(".sysmsg.teenagermodeagreenauthorization.agreenauthorizationtime"), kc.e());
        long jU2 = x8.U((String) map.get(".sysmsg.teenagermodeagreenauthorization.requestauthorizationmsgid"), 0L);
        e0 e0Var = new e0();
        e0Var.field_businessKey = str4;
        e0Var.field_businessType = iO;
        e0Var.field_guardianUserName = str2;
        e0Var.field_wardUserName = str3;
        e0Var.field_time = jU * 1000;
        e0Var.field_msgSvrId = jU2;
        n44.j.f308728a.a().replace(e0Var);
        AgreeAuthorizationChangeEvent agreeAuthorizationChangeEvent = new AgreeAuthorizationChangeEvent();
        agreeAuthorizationChangeEvent.f51319g.getClass();
        agreeAuthorizationChangeEvent.f51319g.f213554a = iO;
        agreeAuthorizationChangeEvent.e();
        ((t0) t0.f344539d).g(new i(this, str3, str2, iO, jU2));
    }
}
