package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class j3 implements Comparator {
    public j3(WalletCardSelectUI walletCardSelectUI) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((ElementQuery) obj).I - ((ElementQuery) obj2).I;
    }
}
