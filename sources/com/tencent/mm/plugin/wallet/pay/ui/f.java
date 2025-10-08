package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class f implements Comparator {
    public f(WalletChangeBankcardUI walletChangeBankcardUI) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Bankcard bankcard = (Bankcard) obj;
        Bankcard bankcard2 = (Bankcard) obj2;
        if (bankcard.E0()) {
            return -1;
        }
        if (bankcard.K0()) {
            if (!bankcard2.E0()) {
                return -1;
            }
        } else {
            if (x8.R(bankcard.field_forbidWord) < x8.R(bankcard2.field_forbidWord)) {
                return -1;
            }
            if (x8.R(bankcard.field_forbidWord) <= x8.R(bankcard2.field_forbidWord)) {
                return 0;
            }
        }
        return 1;
    }
}
