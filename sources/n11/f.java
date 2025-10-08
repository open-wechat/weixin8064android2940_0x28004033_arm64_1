package n11;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.s27;
import wq4.w27;

/* loaded from: classes8.dex */
public class f extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        w27 w27Var = (w27) obj;
        if (x8.K0(str) && x8.K0(str2)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdGetContact", "invalid username & appId", null);
            return Boolean.FALSE;
        }
        e65.b bVarB = e65.u.b();
        bVarB.b();
        int i16 = w27Var.f413105d.f409550f;
        o11.f.INSTANCE.b(i16, 24);
        com.tencent.mm.plugin.appbrand.config.p.j(str, true, new d(this, str, bVarB, i16), new e(this));
        return Boolean.TRUE;
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((w27) obj).f413105d;
    }

    @Override // n11.a
    public String e() {
        return "CmdGetContact";
    }
}
