package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class l7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f168245a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI.AnonymousClass46 f168246b;

    public l7(WalletLqtSaveFetchUI.AnonymousClass46 anonymousClass46, List list) {
        this.f168246b = anonymousClass46;
        this.f168245a = list;
    }

    @Override // a65.a
    public Object call(Object obj) throws Throwable {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI;
        boolean z16;
        WalletLqtSaveFetchUI.AnonymousClass46 anonymousClass46 = this.f168246b;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI2 = WalletLqtSaveFetchUI.this;
        int i16 = WalletLqtSaveFetchUI.L1;
        Iterator it = walletLqtSaveFetchUI2.V6().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            walletLqtSaveFetchUI = WalletLqtSaveFetchUI.this;
            if (!zHasNext) {
                break;
            }
            Bankcard bankcard = (Bankcard) it.next();
            Iterator it5 = this.f168245a.iterator();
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
