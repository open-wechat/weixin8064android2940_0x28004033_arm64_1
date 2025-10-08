package qe4;

import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import me4.f1;
import re4.e;
import re4.f;
import re4.g;
import re4.h;
import re4.i;
import re4.j;
import re4.k;
import re4.l;
import re4.m;
import re4.n;
import rf4.z0;

/* loaded from: classes10.dex */
public abstract class a {
    public static re4.b a(Authen authen, Orders orders, boolean z16) {
        String str;
        if (authen == null || orders == null) {
            m2.j("MicroMsg.CgiManager", "empty authen or orders", null);
            return null;
        }
        PayInfo payInfo = authen.f169538v;
        if (payInfo != null) {
            m2.j("MicroMsg.CgiManager", "get reqKey from payInfo", null);
            str = payInfo.f181654m;
        } else {
            str = "";
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.CgiManager", "get reqKey from orders", null);
            str = orders.f169643e;
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.CgiManager", "empty reqKey!", null);
            return new re4.b(authen, orders, z16);
        }
        m2.j("MicroMsg.CgiManager", "authen reqKey: %s", str);
        m2.j("MicroMsg.CgiManager", "authen go new split cgi", null);
        return str.startsWith("sns_aa_") ? new re4.a(authen, orders, z16) : str.startsWith("sns_tf_") ? new m(authen, orders, z16) : str.startsWith("sns_ff_") ? new e(authen, orders, z16) : str.startsWith("ts_") ? new g(authen, orders, z16) : str.startsWith("sns_") ? new j(authen, orders, z16) : str.startsWith("offline_") ? new h(authen, orders, z16) : str.startsWith("up_") ? new n(authen, orders, z16) : str.startsWith("seb_ff_") ? new i(authen, orders, z16) : str.startsWith("tax_") ? new l(authen, orders, z16) : str.startsWith("dc_") ? new re4.d(authen, orders, z16) : new re4.b(authen, orders, z16);
    }

    public static re4.c b(Authen authen, Orders orders, boolean z16) {
        boolean z17;
        PayInfo payInfo;
        boolean z18 = false;
        if (f1.aa().da().f345175m == null || (payInfo = authen.f169538v) == null || z16) {
            z17 = false;
        } else {
            int i16 = payInfo.f181649e;
            z17 = true;
            if (i16 == 31 || i16 == 32 || i16 == 33 || i16 == 42 || i16 == 37 || i16 == 56) {
                z17 = false;
                z18 = true;
            }
        }
        m2.j("MicroMsg.CgiManager", "isLqtSns: %s, isLqtTs: %s, isBalance: %s", Boolean.valueOf(z18), Boolean.valueOf(z17), Boolean.valueOf(z16));
        return z18 ? new k(authen, orders, z16) : z17 ? new f(authen, orders, z16) : new re4.c(authen, orders, z16);
    }

    public static ue4.b c(z0 z0Var, Orders orders) {
        boolean z16;
        boolean z17 = false;
        if (f1.aa().da().f345175m == null || z0Var.f345206n == null || !z0Var.f345197e.equals(f1.aa().da().f345175m.field_bankcardType)) {
            z16 = false;
        } else {
            int i16 = z0Var.f345206n.f181649e;
            z16 = true;
            if (i16 == 31 || i16 == 32 || i16 == 33 || i16 == 42 || i16 == 37 || i16 == 56) {
                z16 = false;
                z17 = true;
            }
        }
        m2.j("MicroMsg.CgiManager", "isLqtSns: %s, isLqtTs: %s", Boolean.valueOf(z17), Boolean.valueOf(z16));
        return z17 ? new ue4.i(z0Var, orders) : z16 ? new ue4.e(z0Var, orders) : new ue4.b(z0Var, orders);
    }

    public static ue4.g d(z0 z0Var, Orders orders) {
        String str;
        if (z0Var == null || orders == null) {
            m2.e("MicroMsg.CgiManager", "empty verify or orders", null);
            return null;
        }
        PayInfo payInfo = z0Var.f345206n;
        if (payInfo != null) {
            m2.j("MicroMsg.CgiManager", "get reqKey from payInfo", null);
            str = payInfo.f181654m;
        } else {
            str = "";
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.CgiManager", "get reqKey from orders", null);
            str = orders.f169643e;
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.CgiManager", "empty reqKey!", null);
            return new ue4.g(z0Var, orders);
        }
        m2.j("MicroMsg.CgiManager", "verify reqKey: %s", str);
        m2.j("MicroMsg.CgiManager", "verify go new split cgi", null);
        return str.startsWith("sns_aa_") ? new ue4.a(z0Var, orders) : str.startsWith("sns_tf_") ? new ue4.l(z0Var, orders) : str.startsWith("sns_ff_") ? new ue4.d(z0Var, orders) : str.startsWith("ts_") ? new ue4.f(z0Var, orders) : str.startsWith("sns_") ? new ue4.j(z0Var, orders) : str.startsWith("up_") ? new ue4.m(z0Var, orders) : str.startsWith("seb_ff_") ? new ue4.h(z0Var, orders) : str.startsWith("tax_") ? new ue4.k(z0Var, orders) : str.startsWith("dc_") ? new ue4.c(z0Var, orders) : new ue4.g(z0Var, orders);
    }
}
