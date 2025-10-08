package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class g3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardSelectUI f170252d;

    public g3(WalletCardSelectUI walletCardSelectUI) {
        this.f170252d = walletCardSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16;
        int i17;
        Intent intent = new Intent();
        WalletCardSelectUI walletCardSelectUI = this.f170252d;
        ElementQuery elementQuery = (!walletCardSelectUI.f169932g.isChecked() || (i17 = walletCardSelectUI.f169937o) < 0) ? (!walletCardSelectUI.f169933h.isChecked() || (i16 = walletCardSelectUI.f169938p) < 0) ? null : (ElementQuery) ((LinkedList) walletCardSelectUI.f169931f).get(i16) : (ElementQuery) ((LinkedList) walletCardSelectUI.f169930e).get(i17);
        if (elementQuery != null) {
            intent.putExtra("elemt_query", elementQuery);
            walletCardSelectUI.setResult(-1, intent);
        } else {
            walletCardSelectUI.setResult(0);
        }
        walletCardSelectUI.finish();
        return true;
    }
}
