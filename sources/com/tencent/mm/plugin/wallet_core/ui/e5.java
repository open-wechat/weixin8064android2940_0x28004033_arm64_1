package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class e5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f170217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f170218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f170219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170220g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(WalletOrderInfoNewUI walletOrderInfoNewUI, String str, String str2, int i16) {
        super(false);
        this.f170220g = walletOrderInfoNewUI;
        this.f170217d = str;
        this.f170218e = str2;
        this.f170219f = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22110, 1, this.f170220g.f169997q);
        com.tencent.mm.wallet_core.ui.r1.d0(this.f170217d, this.f170218e, this.f170219f, 8);
    }
}
