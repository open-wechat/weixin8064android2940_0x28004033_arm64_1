package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.plugin.wallet_core.model.Orders;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public enum h0 {
    INSTANCE;


    /* renamed from: d */
    public final Map f170264d = new HashMap();

    h0() {
    }

    public g0 a(Orders orders) {
        String string;
        me4.j0 j0Var;
        if (orders == null || orders.M == null) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder();
            for (int i16 = 0; i16 < orders.M.size(); i16++) {
                sb6.append(((Orders.Commodity) orders.M.get(i16)).f169684r);
            }
            sb6.append("@");
            sb6.append(orders.f169642d);
            string = sb6.toString();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelperPool", "get key null", null);
            return null;
        }
        Map map = this.f170264d;
        if (((HashMap) map).containsKey(string)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavorLogicHelperPool", "hit cache, key:" + string, null);
            WeakReference weakReference = (WeakReference) ((HashMap) map).get(string);
            if (weakReference != null) {
                g0 g0Var = (g0) weakReference.get();
                if (g0Var != null) {
                    return g0Var;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavorLogicHelperPool", "helper null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavorLogicHelperPool", "weakHelper null", null);
            }
        }
        if (orders == null || (j0Var = orders.N) == null) {
            return null;
        }
        g0 g0Var2 = new g0(j0Var);
        ((HashMap) map).put(string, new WeakReference(g0Var2));
        return g0Var2;
    }
}
