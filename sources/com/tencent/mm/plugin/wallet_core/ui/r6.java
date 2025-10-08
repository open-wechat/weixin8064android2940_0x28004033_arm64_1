package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r6 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170567d;

    public r6(WalletOrderInfoOldUI walletOrderInfoOldUI) {
        this.f170567d = walletOrderInfoOldUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        WalletOrderInfoOldUI walletOrderInfoOldUI = this.f170567d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view.getId() == R.id.pdg || view.getId() == R.id.pe9) {
            try {
                String str = (String) view.getTag();
                co.a.makeText(walletOrderInfoOldUI, R.string.f49314ks2, 0).show();
                com.tencent.mm.sdk.platformtools.b0.d(walletOrderInfoOldUI.getContext(), str, str, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOrderInfoOldUI", e16, "", new Object[0]);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
