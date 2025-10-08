package com.tencent.mm.plugin.wallet.balance.ui;

import android.app.Dialog;
import android.content.Intent;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pb0;
import wq4.y45;

/* loaded from: classes10.dex */
public class y1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.z0 f168514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dialog f168515b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168516c;

    public y1(WalletBalanceSaveUI walletBalanceSaveUI, com.tencent.mm.plugin.wallet.balance.model.lqt.z0 z0Var, Dialog dialog) {
        this.f168516c = walletBalanceSaveUI;
        this.f168514a = z0Var;
        this.f168515b = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) throws ClassNotFoundException {
        y45 y45Var = (y45) obj;
        if (y45Var != null) {
            m2.j("MicroMsg.WalletBalanceSaveUI", "fetch detail success, account_type: %s, is_hide_close_account_btn: %s", Integer.valueOf(y45Var.C), Boolean.valueOf(y45Var.B));
            this.f168514a.f167732e.b(y45Var.C, 8);
            m2.j("MicroMsg.WalletBalanceSaveUI", "goWalletLqtSaveFetchUI()", null);
            Dialog dialog = this.f168515b;
            if (dialog != null) {
                dialog.dismiss();
            }
            ArrayList<String> arrayList = new ArrayList<>();
            LinkedList linkedList = y45Var.f414910q;
            if (linkedList != null && linkedList.size() > 0) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    pb0 pb0Var = (pb0) it.next();
                    if (!x8.K0(pb0Var.f407255d) && !x8.K0(pb0Var.f407257f)) {
                        arrayList.add(String.format("%s||%s", pb0Var.f407255d, pb0Var.f407257f));
                    }
                }
            }
            WalletBalanceSaveUI walletBalanceSaveUI = this.f168516c;
            Intent intent = new Intent(walletBalanceSaveUI.getContext(), (Class<?>) WalletLqtSaveFetchUI.class);
            intent.putExtra("lqt_save_fund_code", y45Var.f414912r);
            intent.putExtra("lqt_account_type", y45Var.C);
            intent.putExtra("lqt_fund_spid", y45Var.D);
            intent.putExtra("lqt_save_fetch_mode", 1);
            intent.putExtra("lqt_is_show_protocol", y45Var.f414906o == 1);
            intent.putExtra("lqt_is_agree_protocol", y45Var.f414907p == 1);
            intent.putExtra("operate_id", walletBalanceSaveUI.f167814s.f279728e);
            intent.putStringArrayListExtra("lqt_protocol_list", arrayList);
            intent.putExtra("lqt_profile_wording", y45Var.f414930z);
            intent.putExtra("entrance_type", 8);
            intent.putExtra("fill_money", walletBalanceSaveUI.f167807i.getText());
            Bankcard bankcard = walletBalanceSaveUI.f167805g;
            if (bankcard != null) {
                intent.putExtra("card_serial", bankcard.field_bindSerial);
            }
            if (!((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(walletBalanceSaveUI.getContext(), intent, new x1(this))) {
                walletBalanceSaveUI.startActivityForResult(intent, 3);
            }
        } else {
            m2.j("MicroMsg.WalletBalanceSaveUI", "fetch detail failed", null);
        }
        return null;
    }
}
