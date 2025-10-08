package n11;

import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.b17;
import wq4.e37;
import wq4.kv3;
import wq4.s27;
import wq4.u20;
import wq4.wz6;

/* loaded from: classes8.dex */
public final class q extends a {
    @Override // n11.a
    public Object b(String username, String appId, Object obj) {
        e37 wxaSyncPreLaunchCmd = (e37) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(wxaSyncPreLaunchCmd, "wxaSyncPreLaunchCmd");
        if (x8.K0(username) && x8.K0(appId)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdPreLaunch", "invalid username & appId", null);
            return Boolean.FALSE;
        }
        try {
            g(username, appId, wxaSyncPreLaunchCmd.f397891d.f409550f);
            return Boolean.TRUE;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.Predownload.CmdPreLaunch", e16, "", new Object[0]);
            return Boolean.FALSE;
        }
    }

    @Override // n11.a
    public s27 d(Object obj) {
        e37 wxaSyncPreLaunchCmd = (e37) obj;
        kotlin.jvm.internal.o.g(wxaSyncPreLaunchCmd, "wxaSyncPreLaunchCmd");
        s27 Base = wxaSyncPreLaunchCmd.f397891d;
        kotlin.jvm.internal.o.f(Base, "Base");
        return Base;
    }

    @Override // n11.a
    public String e() {
        return "CmdPreLaunch";
    }

    public final boolean g(String str, String str2, int i16) {
        kv3 kv3Var = new kv3();
        wz6 wz6Var = new wz6();
        wz6Var.f413870d = 0;
        wz6Var.f413871e = 0;
        wz6Var.f413872f = 0;
        wz6Var.f413874h = 1;
        wz6Var.f413873g = "";
        wz6Var.f413875i = 0;
        kv3Var.f403482e = wz6Var;
        kv3Var.f403483f = 3;
        kv3Var.f403481d = str2;
        kv3Var.f403491q = str;
        kv3Var.f403492r = true;
        b17 b17Var = new b17();
        ICommLibReader iCommLibReaderA = e7.a();
        b17Var.f395251d = iCommLibReaderA != null ? iCommLibReaderA.i() : -1;
        kv3Var.f403485h = b17Var;
        u20 u20Var = new u20();
        u20Var.f411239f = 1;
        kv3Var.f403497w = u20Var;
        new i91.e(kv3Var, false).j().H(new p(str, str2, i16));
        return true;
    }
}
