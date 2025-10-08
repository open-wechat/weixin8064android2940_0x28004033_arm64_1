package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.sdk.event.IEvent;
import nt0.l8;
import nt0.n8;

/* loaded from: classes9.dex */
public class f4 extends com.tencent.mm.sdk.event.n {
    public f4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LogoutEvent logoutEvent = (LogoutEvent) iEvent;
        n7 n7Var = n7.f50963f;
        if (logoutEvent.f51831g.f213154a != 2) {
            com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_TOOLS_REMOVE_COOKIE");
            try {
                com.tencent.mm.sdk.platformtools.r4.H("__webView_ad").R("AdWUID");
                com.tencent.xweb.z2.c(true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "clearAllWebViewCache", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "clear cookie failed : %s", e16);
            }
        }
        if (rg0.j1.a()) {
            int i16 = logoutEvent.f51831g.f213154a;
            boolean z16 = i16 == 3;
            boolean z17 = i16 == 1;
            if (z16) {
                l8.f314322c.d("login_user_name", "");
                rg0.m.v();
            } else {
                if (z17) {
                    rg0.m.v();
                    com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putBoolean("last_logout_switch_account", false).commit();
                }
                l8.f314322c.c((String) n8.b().q().l(6, null), n8.b().q().q(9, 0), (String) n8.b().q().l(5, null));
            }
        }
        return false;
    }
}
