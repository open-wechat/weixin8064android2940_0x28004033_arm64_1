package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.x2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Date;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168628d;

    public v(WalletBankcardManageUI walletBankcardManageUI) {
        this.f168628d = walletBankcardManageUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        WalletBankcardManageUI walletBankcardManageUI = this.f168628d;
        if (id6 == R.id.f43784pc1) {
            rf4.n nVarA = rf4.n.a();
            if (nVarA.b()) {
                e1.r(walletBankcardManageUI, nVarA.f345073b, walletBankcardManageUI.getString(R.string.f46545yv));
                ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                r1.s0(19, 1);
                walletBankcardManageUI.L6(null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 2);
            }
        } else if (view.getId() == R.id.pc6) {
            Object tag = view.getTag();
            long time = new Date().getTime();
            view.setTag(Long.valueOf(time));
            if (tag != null && time - ((Long) tag).longValue() < 1000) {
                ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Intent intent = new Intent();
            intent.putExtra(x2.f199149r, true);
            intent.putExtra("rawUrl", walletBankcardManageUI.f168544u.field_loan_jump_url);
            r1.W(walletBankcardManageUI.getContext(), intent);
            j1.i();
            j1.u().d().x(y2.USERINFO_LOAN_ENTRANCE_RED_POINT_INT, Integer.valueOf(walletBankcardManageUI.f168544u.field_red_dot_index));
            r1.s0(6, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
