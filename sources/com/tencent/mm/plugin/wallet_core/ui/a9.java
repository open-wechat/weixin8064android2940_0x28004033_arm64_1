package com.tencent.mm.plugin.wallet_core.ui;

import java.util.Comparator;
import wq4.lc;

/* loaded from: classes10.dex */
public class a9 implements Comparator {
    public a9(WalletSwitchVerifyPhoneUI walletSwitchVerifyPhoneUI) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        lc lcVar = (lc) obj;
        lc lcVar2 = (lc) obj2;
        if (lcVar != null && lcVar2 != null) {
            if ("wx".equals(lcVar.f403938d) && "cft".equals(lcVar2.f403938d)) {
                return -1;
            }
            if ("cft".equals(lcVar.f403938d) && "wx".equals(lcVar2.f403938d)) {
                return 1;
            }
        }
        return 0;
    }
}
