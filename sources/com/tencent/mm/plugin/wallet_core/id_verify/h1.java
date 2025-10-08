package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class h1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameInputAddressUI f169367d;

    public h1(WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI) {
        this.f169367d = wcPayRealnameInputAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI = this.f169367d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "[onMenuItemClick] mIsKeyBoardShow\uff1a%s", Boolean.valueOf(wcPayRealnameInputAddressUI.f169239s));
        if (wcPayRealnameInputAddressUI.f169239s) {
            wcPayRealnameInputAddressUI.hideVKB();
            wcPayRealnameInputAddressUI.f169239s = false;
        } else {
            wcPayRealnameInputAddressUI.setResult(0);
            wcPayRealnameInputAddressUI.finish();
        }
        return false;
    }
}
