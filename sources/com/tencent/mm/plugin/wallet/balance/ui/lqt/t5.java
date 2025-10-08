package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class t5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ye4.d f168360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f168361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f168362f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168363g;

    public t5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, ye4.d dVar, int i16, String str) {
        this.f168363g = walletLqtSaveFetchUI;
        this.f168360d = dVar;
        this.f168361e = i16;
        this.f168362f = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        ye4.d dVar = this.f168360d;
        if (dVar == null) {
            return;
        }
        int i17 = this.f168361e;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168363g;
        WalletLqtSaveFetchUI.L6(walletLqtSaveFetchUI, i17);
        dVar.c();
        if (i16 < ((LinkedList) walletLqtSaveFetchUI.f168058y0).size()) {
            Bankcard bankcard = (Bankcard) ((LinkedList) walletLqtSaveFetchUI.f168058y0).get(i16);
            walletLqtSaveFetchUI.X = bankcard.field_bindSerial;
            walletLqtSaveFetchUI.Y = bankcard;
            walletLqtSaveFetchUI.Y6(false);
            if (walletLqtSaveFetchUI.T != 2) {
                if (walletLqtSaveFetchUI.G && !bankcard.E0()) {
                    WalletLqtSaveFetchUI.M6(walletLqtSaveFetchUI);
                }
                walletLqtSaveFetchUI.j7(walletLqtSaveFetchUI.f168032i.getText(), false);
                return;
            }
            String str = this.f168362f;
            if (TextUtils.isEmpty(str) || bankcard.E0()) {
                walletLqtSaveFetchUI.f168032i.d();
                return;
            }
            walletLqtSaveFetchUI.f168032i.setText(str);
            walletLqtSaveFetchUI.f168032i.getContentEt().requestFocus();
            walletLqtSaveFetchUI.showWcKb();
        }
    }
}
