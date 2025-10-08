package hy2;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import io.flutter.embedding.android.KeyboardMap;
import java.util.Map;
import nt0.ac;
import rg0.j1;
import wq4.b4;

/* loaded from: classes9.dex */
public class q0 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        if (j1.a()) {
            b4 b4Var = p0Var.f66635a;
            if (b4Var.f395286g == 10002) {
                String strG = yy0.j1.g(b4Var.f395287h);
                if (x8.K0(strG)) {
                    m2.s("MicroMsg.Tinker.TinkerBootsSysCmdMsgListener", "msg content is null", null);
                    return;
                }
                m2.j("MicroMsg.Tinker.TinkerBootsSysCmdMsgListener", "onReciveMsg :%s", strG);
                Map mapC = da.c(strG, "sysmsg", null);
                if (mapC == null || mapC.size() <= 0) {
                    return;
                }
                String str = (String) mapC.get(".sysmsg.$type");
                if (x8.K0(str) || !str.equalsIgnoreCase("prconfignotify")) {
                    return;
                }
                int iD1 = x8.D1((String) mapC.get(".sysmsg.boots.ignorenetwork"), 0);
                String str2 = (String) mapC.get(".sysmsg.boots.xmlkey");
                if (str2 == null) {
                    str2 = "";
                }
                m2.j("MicroMsg.Tinker.TinkerBootsSysCmdMsgListener", "ignore:%s md5 %s start checkout tinker update. try to do update.", Integer.valueOf(iD1), str2);
                kg5.b.e().d("uin", String.valueOf(rg0.m.i() & KeyboardMap.kValueMask)).d("network", String.valueOf((w4.y(a3.f181960a) || iD1 == 1) ? 3 : 2));
                if (!x8.K0(str2)) {
                    kg5.b.e().d("xmlkey", str2);
                }
                kg5.b.e().a(true);
            }
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
