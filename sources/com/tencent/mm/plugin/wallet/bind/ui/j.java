package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import me4.f1;
import rf4.x1;
import tw4.e1;

/* loaded from: classes10.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardDetailUI f168615d;

    public j(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168615d = walletBankcardDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ArrayList arrayListH = f1.aa().da().h();
        WalletBankcardDetailUI walletBankcardDetailUI = this.f168615d;
        if (arrayListH != null && arrayListH.size() > 1) {
            x1 x1VarDa = f1.aa().da();
            String str = walletBankcardDetailUI.f168523e.field_bindSerial;
            x1VarDa.getClass();
        }
        ArrayList arrayList = new ArrayList();
        e1.h(this.f168615d, null, (String[]) arrayList.toArray(new String[arrayList.size()]), walletBankcardDetailUI.getString(R.string.kn2), false, new i(this));
        return true;
    }
}
