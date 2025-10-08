package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class i3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70189d;

    public i3(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70189d = walletSelectAddrUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        HashMap map = new HashMap();
        WalletSelectAddrUI walletSelectAddrUI = this.f70189d;
        map.put("enter_scene_address", Integer.valueOf(walletSelectAddrUI.f70135w));
        map.put("page_state", Integer.valueOf(walletSelectAddrUI.f70137y ? 2 : 1));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("add_address", "view_clk", map, 33328);
        walletSelectAddrUI.L6(0, 1);
        return true;
    }
}
