package com.tencent.mm.plugin.wallet.bind.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class d {
    public static boolean a(Bankcard bankcard) {
        String[] strArrSplit;
        if (bankcard == null) {
            return false;
        }
        j1.i();
        String str = (String) j1.u().d().l(196659, null);
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("&")) != null && strArrSplit.length != 0) {
            for (String str2 : strArrSplit) {
                if (str2 != null && str2.equals(bankcard.field_bankcardType)) {
                    return false;
                }
            }
        }
        return true;
    }
}
