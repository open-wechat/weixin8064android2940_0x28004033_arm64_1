package ud0;

import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;

@cv4.b
/* loaded from: classes6.dex */
public class i extends w implements l {
    public int aa(d0 d0Var, int i16) {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0Var, i16);
        m2.j("MicroMsg.GameExptManager", "gamelog.exp, getExpt, key: %s, result: %d", d0Var.name(), Integer.valueOf(iSa));
        return iSa;
    }

    public String da(d0 d0Var, String str) {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0Var, str, true);
        m2.j("MicroMsg.GameExptManager", "gamelog.exp, getExpt, key: %s, result: %s", d0Var.name(), strFa);
        return strFa;
    }

    public boolean fa(d0 d0Var, boolean z16) {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0Var, z16);
        m2.j("MicroMsg.GameExptManager", "gamelog.exp, getExpt, key: %s, result: %b", d0Var.name(), Boolean.valueOf(zNa));
        return zNa;
    }
}
