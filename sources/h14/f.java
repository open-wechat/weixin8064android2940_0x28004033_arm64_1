package h14;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import i14.g0;
import rd5.t0;
import tf1.l;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes10.dex */
public class f implements l {
    @Override // tf1.l
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        m2.j("SoterHandleAuthResponse", "autoAuth: %s", Boolean.valueOf(z16));
        ((t0) t0.f344539d).g(new e(this));
        if (!z16 && md5.d.b().d() && ((String) md5.d.b().a().get(1)).equals("WechatAuthKeyPay&null")) {
            m2.j("SoterHandleAuthResponse", "init error, reinit", null);
            md5.d dVarB = md5.d.b();
            dVarB.getClass();
            synchronized (md5.d.class) {
                dVarB.f304368b = false;
            }
            e14.g gVar = (e14.g) n0.c(e14.g.class);
            gVar.getClass();
            g0.f();
            new e4(new e14.f(gVar), true).c(100L, 1000L);
        }
    }

    @Override // tf1.l
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
