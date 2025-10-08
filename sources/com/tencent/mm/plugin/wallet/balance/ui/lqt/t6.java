package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ya5;

/* loaded from: classes10.dex */
public class t6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f168364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u6 f168365b;

    public t6(u6 u6Var, int i16) {
        this.f168365b = u6Var;
        this.f168364a = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ya5 ya5Var = (ya5) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "redeem succ: %s, is_realtime_arrivial: %s, is_redeem_into_pocket: %s", ya5Var, Boolean.valueOf(ya5Var.f415056f), Boolean.valueOf(ya5Var.f415057g));
        u6 u6Var = this.f168365b;
        u6Var.f168381d.a7();
        boolean z16 = ya5Var.f415056f;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = u6Var.f168381d;
        if (z16 && ya5Var.f415057g) {
            Intent intent = new Intent(walletLqtSaveFetchUI, (Class<?>) WalletLqtSaveFetchFinishUI.class);
            intent.putExtra("key_amount", com.tencent.mm.wallet_core.ui.r1.j("" + this.f168364a, "100", 2, RoundingMode.HALF_UP));
            intent.putExtra("key_mode", 2);
            WalletLqtSaveFetchUI walletLqtSaveFetchUI2 = u6Var.f168381d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(walletLqtSaveFetchUI2, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$31$4", "call", "(Lcom/tencent/mm/protocal/protobuf/RedeemFundRes;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            walletLqtSaveFetchUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(walletLqtSaveFetchUI2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$31$4", "call", "(Lcom/tencent/mm/protocal/protobuf/RedeemFundRes;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent2 = new Intent(walletLqtSaveFetchUI, (Class<?>) WalletLqtSaveFetchFinishProgressNewUI.class);
            try {
                intent2.putExtra("key_redeem_res", ya5Var.toByteArray());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchUI", e16, "pass redeemFundRes error: %s", e16.getMessage());
            }
            WalletLqtSaveFetchUI walletLqtSaveFetchUI3 = u6Var.f168381d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(walletLqtSaveFetchUI3, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$31$4", "call", "(Lcom/tencent/mm/protocal/protobuf/RedeemFundRes;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            walletLqtSaveFetchUI3.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(walletLqtSaveFetchUI3, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$31$4", "call", "(Lcom/tencent/mm/protocal/protobuf/RedeemFundRes;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        walletLqtSaveFetchUI.finish();
        return null;
    }
}
