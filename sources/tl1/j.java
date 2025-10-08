package tl1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.b1;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes9.dex */
public final class j implements tf1.l {
    @Override // tf1.l
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        s sVar = (s) ((ol1.w) n0.c(ol1.w.class));
        sVar.getClass();
        m2.j("MicroMsg.ReliableSync.Service", "onAuthResponse() called autoAuth = " + z16, null);
        if (b1.b()) {
            m2.j("MicroMsg.ReliableSync.Service", "onAuthResponse() called needInit. do not sync", null);
        } else {
            sVar.aa(1);
        }
    }

    @Override // tf1.l
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
