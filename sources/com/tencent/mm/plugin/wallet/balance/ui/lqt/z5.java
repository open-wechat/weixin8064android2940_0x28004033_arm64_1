package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class z5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f168452a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168453b;

    public z5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, List list) {
        this.f168453b = walletLqtSaveFetchUI;
        this.f168452a = list;
    }

    @Override // a65.a
    public Object call(Object obj) throws Throwable {
        boolean z16;
        int i16 = WalletLqtSaveFetchUI.L1;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168453b;
        Iterator it = walletLqtSaveFetchUI.V6().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Bankcard bankcard = (Bankcard) it.next();
            Iterator it5 = this.f168452a.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z16 = false;
                    break;
                }
                if (bankcard.field_bindSerial.equals(((Bankcard) it5.next()).field_bindSerial)) {
                    z16 = true;
                    break;
                }
            }
            if (!z16) {
                walletLqtSaveFetchUI.X = bankcard.field_bindSerial;
                walletLqtSaveFetchUI.Y = bankcard;
                break;
            }
        }
        walletLqtSaveFetchUI.Y6(false);
        return null;
    }
}
