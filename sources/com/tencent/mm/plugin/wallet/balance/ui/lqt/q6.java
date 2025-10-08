package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ok3;
import wq4.qi4;
import wq4.u45;

/* loaded from: classes10.dex */
public class q6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f168323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u6 f168324b;

    public q6(u6 u6Var, int i16) {
        this.f168324b = u6Var;
        this.f168323a = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws ClassNotFoundException {
        u45 u45Var = (u45) obj;
        if (u45Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "save failed, qryPurchaseResultRes is null", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "save finish: %s", Integer.valueOf(u45Var.f411321f));
            u6 u6Var = this.f168324b;
            u6Var.f168381d.a7();
            WalletLqtSaveFetchUI walletLqtSaveFetchUI = u6Var.f168381d;
            Intent intent = new Intent(walletLqtSaveFetchUI, (Class<?>) WalletLqtSaveFetchFinishUI.class);
            intent.putExtra("key_amount", com.tencent.mm.wallet_core.ui.r1.j("" + this.f168323a, "100", 2, RoundingMode.HALF_UP));
            intent.putExtra("key_mode", 1);
            intent.putExtra("profile_date_wording", u45Var.f411323h);
            ok3 ok3Var = u45Var.f411324i;
            if (ok3Var != null) {
                try {
                    intent.putExtra("key_guide_cell", ok3Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchUI", e16, "", new Object[0]);
                }
            }
            qi4 qi4Var = u45Var.f411327o;
            if (qi4Var != null) {
                try {
                    intent.putExtra("key_operation_view", qi4Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchUI", e17, "", new Object[0]);
                }
            }
            if (!x8.K0(u45Var.f411325m)) {
                intent.putExtra("KEY_Purchase_Result_Wording", u45Var.f411325m);
            }
            if (!x8.K0(u45Var.f411326n)) {
                intent.putExtra("KEY_Confirm_Result_Wording", u45Var.f411326n);
            }
            intent.putExtra("entrance_type", walletLqtSaveFetchUI.getIntent().getIntExtra("entrance_type", 0));
            if (walletLqtSaveFetchUI.getIntent().getIntExtra("is_from_kinda_balance", 0) == 1) {
                intent.putExtra("is_from_kinda_balance", 1);
                walletLqtSaveFetchUI.startActivityForResult(intent, 4097);
            } else {
                WalletLqtSaveFetchUI walletLqtSaveFetchUI2 = u6Var.f168381d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(walletLqtSaveFetchUI2, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$31$2", "call", "(Lcom/tencent/mm/protocal/protobuf/QryPurchaseResultRes;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                walletLqtSaveFetchUI2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(walletLqtSaveFetchUI2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$31$2", "call", "(Lcom/tencent/mm/protocal/protobuf/QryPurchaseResultRes;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                walletLqtSaveFetchUI.finish();
            }
        }
        return null;
    }
}
