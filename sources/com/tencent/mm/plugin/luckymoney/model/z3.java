package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public class z3 {

    /* renamed from: b */
    public final Object f137046b = new Object();

    /* renamed from: a */
    public final Set f137045a = new HashSet();

    public z3() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_PAYMSGID_STRING_SYNC, "");
        if (x8.K0(str)) {
            return;
        }
        for (String str2 : str.split(",")) {
            this.f137045a.add(str2);
        }
    }

    public boolean a(String str) {
        synchronized (this.f137046b) {
            if (((HashSet) this.f137045a).contains(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyMsg", "has contains msg, %s", str);
                return false;
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_PAYMSGID_STRING_SYNC;
            StringBuilder sb6 = new StringBuilder((String) r2VarD.m(y2Var, ""));
            if (((HashSet) this.f137045a).size() <= 0) {
                sb6.append(str);
            } else {
                sb6.append(",");
                sb6.append(str);
            }
            rg0.j1.u().d().x(y2Var, sb6.toString());
            return ((HashSet) this.f137045a).add(str);
        }
    }

    public void b(String str) {
        synchronized (this.f137046b) {
            ((HashSet) this.f137045a).remove(str);
            StringBuilder sb6 = new StringBuilder();
            Iterator it = ((HashSet) this.f137045a).iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(",");
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_PAYMSGID_STRING_SYNC, sb6.length() == 0 ? sb6.toString() : sb6.substring(0, sb6.length() - 1));
        }
    }
}
