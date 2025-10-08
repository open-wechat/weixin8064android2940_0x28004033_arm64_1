package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Orders;

/* loaded from: classes10.dex */
public class m5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Orders.ShowInfo f170463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(WalletOrderInfoNewUI walletOrderInfoNewUI, Orders.ShowInfo showInfo) {
        super(false);
        this.f170464e = walletOrderInfoNewUI;
        this.f170463d = showInfo;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Orders.ShowInfo showInfo = this.f170463d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onClick showInfo, jump url: %s", showInfo.f169782n);
        this.f170464e.X6(showInfo.f169782n);
    }
}
