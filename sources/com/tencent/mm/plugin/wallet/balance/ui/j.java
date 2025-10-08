package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes10.dex */
public class j implements t4 {

    /* renamed from: d */
    public final /* synthetic */ k f167876d;

    public j(k kVar) {
        this.f167876d = kVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        k kVar = this.f167876d;
        rf4.e[] eVarArr = kVar.f167879d.f345013j.f344986a;
        if (eVarArr == null || itemId >= eVarArr.length) {
            return;
        }
        rf4.e eVar = eVarArr[itemId];
        m2.j("MicroMsg.WalletBalanceFetchUI", "jump type: %s, url: %s", Integer.valueOf(eVar.f344998c), eVar.f344999d);
        int i17 = eVar.f344998c;
        if (i17 == 1) {
            com.tencent.mm.wallet_core.ui.r1.Y(kVar.f167880e.getContext(), eVar.f344999d, true);
        } else {
            if (i17 != 2) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.d0(eVar.f345000e, eVar.f345001f, 0, 1000);
        }
    }
}
