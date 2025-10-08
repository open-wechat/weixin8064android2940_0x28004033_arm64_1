package com.tencent.mm.plugin.address.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.n4;

/* loaded from: classes6.dex */
public class v2 implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70263a;

    public v2(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70263a = walletSelectAddrUI;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        WalletSelectAddrUI walletSelectAddrUI = this.f70263a;
        g4Var.g(1, walletSelectAddrUI.getString(R.string.hti), R.raw.pencil_rectangle_filled);
        if (view.findViewById(R.id.sb9).getVisibility() == 8) {
            g4Var.g(2, walletSelectAddrUI.getString(R.string.hte), R.raw.copy_filled);
        }
        g4Var.g(3, walletSelectAddrUI.getString(R.string.htf), R.raw.trash_on_filled);
    }
}
