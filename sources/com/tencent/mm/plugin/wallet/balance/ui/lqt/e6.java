package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class e6 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ f6 f168141d;

    public e6(f6 f6Var) {
        this.f168141d = f6Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        f6 f6Var = this.f168141d;
        if (itemId < f6Var.f168156a.size()) {
            com.tencent.mm.wallet_core.ui.r1.Y(f6Var.f168157b, ((String) f6Var.f168156a.get(itemId)).split("\\|\\|")[1], false);
        }
    }
}
