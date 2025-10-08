package ty1;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import nt0.cc;
import r53.q3;
import wq4.b4;
import wq4.oh5;

/* loaded from: classes6.dex */
public final class g implements c {
    @Override // ty1.c
    public void a() {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_plus_tool_voice_inpput_wetype_reddot, "", true);
        if (x8.K0(strFa)) {
            return;
        }
        try {
            b4 b4Var = new b4();
            b4Var.f395286g = 10002;
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = strFa;
            oh5Var.f406578e = true;
            b4Var.f395287h = oh5Var;
            p0 p0Var = new p0(b4Var, false, false, false);
            ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
            cc.f314154a.v5(p0Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.WeTypeRingtoneSingleton", e16, null, new Object[0]);
        }
    }
}
