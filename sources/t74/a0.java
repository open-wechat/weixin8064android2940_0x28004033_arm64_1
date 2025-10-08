package t74;

import android.content.Context;
import b94.l3;
import b94.n3;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import f74.k8;
import gf5.zb0;
import pa0.m4;
import urgen.ur_0025.UR_5769;
import vj.i9;
import vj.k9;

/* loaded from: classes9.dex */
public final class a0 implements sg0.w {
    @Override // sg0.w
    public void onNetworkChange(int i16) {
        l3 l3VarIa;
        i9 i9VarMa = ((m4) ((k9) n0.c(k9.class))).Ma();
        if (i9VarMa == null || (l3VarIa = ((k8) i9VarMa).Ia()) == null) {
            return;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        UR_5769.UR_34C7(((n3) l3VarIa).getCppPointer(), (w4.i(context) == 0 ? zb0.TingNetType_Wifi : w4.r(context) ? zb0.TingNetType_5G : w4.q(context) ? zb0.TingNetType_4G : w4.p(context) ? zb0.TingNetType_3G : w4.o(context) ? zb0.TingNetType_2G : zb0.TingNetType_Unknown).f246629d);
    }
}
