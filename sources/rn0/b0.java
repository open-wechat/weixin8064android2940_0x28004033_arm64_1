package rn0;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class b0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f347215a;

    public b0(String str) {
        this.f347215a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        e65.b bVarC = e65.u.c();
        String str = this.f347215a;
        vj.o oVarB = bu0.z.b(str);
        if (oVarB == null || x8.K0(oVarB.field_appId)) {
            if (oVarB == null) {
                vj.o oVar = new vj.o();
                oVar.field_username = str;
                m2.j("MicroMsg.AppMsgBizClickHandler", "insert stub bizInfo, username: %s, success: %b", str, Boolean.valueOf(x2.Ka().update(oVar, new String[0])));
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 3, 1L, false);
            if (!x2.da().c(str, new a0(str, bVarC))) {
                m2.s("MicroMsg.AppMsgBizClickHandler", "try2UpdateBizAttributes fail", null);
                bVarC.a(new n0(2, "flush bizInfo fail"));
            }
        } else {
            bVarC.c(Boolean.TRUE);
        }
        return null;
    }
}
