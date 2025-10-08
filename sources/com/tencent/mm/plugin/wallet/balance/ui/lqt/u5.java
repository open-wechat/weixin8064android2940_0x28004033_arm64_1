package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.text.TextUtils;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class u5 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ye4.d f168377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f168378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f168379c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168380d;

    public u5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, ye4.d dVar, int i16, String str) {
        this.f168380d = walletLqtSaveFetchUI;
        this.f168377a = dVar;
        this.f168378b = i16;
        this.f168379c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws Throwable {
        ye4.d dVar = this.f168377a;
        if (dVar == null) {
            return;
        }
        int i16 = this.f168378b;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168380d;
        WalletLqtSaveFetchUI.L6(walletLqtSaveFetchUI, i16);
        dVar.c();
        if (dVar.f435252m < ((LinkedList) walletLqtSaveFetchUI.f168058y0).size()) {
            Bankcard bankcard = (Bankcard) ((LinkedList) walletLqtSaveFetchUI.f168058y0).get(dVar.f435252m);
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
            String str = this.f168379c;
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
