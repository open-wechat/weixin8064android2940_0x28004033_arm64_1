package dy;

import android.content.Context;
import bv4.n0;
import gf5.m5;
import gf5.x5;
import jy.c;
import kotlin.jvm.internal.o;
import ox.x1;
import ux.d1;

/* loaded from: classes7.dex */
public final class b extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        if (jumpInfo.e().b() == null) {
            callback.b("jumpInfo.nativeInfo.params is null");
            return;
        }
        m5 m5Var = new m5();
        m5Var.parseFrom(jumpInfo.e().b().g());
        boolean[] zArr = m5Var.f242220m;
        String str = zArr[2] ? m5Var.f242215e : "";
        if (str == null || str.length() == 0) {
            callback.b("orderId is null");
            return;
        }
        x1 x1Var = (x1) n0.c(x1.class);
        Context context2 = context.f313045a;
        String str2 = zArr[2] ? m5Var.f242215e : "";
        o.f(str2, "getOrderId(...)");
        ((d1) x1Var).sa(context2, str2, new a(callback));
    }
}
