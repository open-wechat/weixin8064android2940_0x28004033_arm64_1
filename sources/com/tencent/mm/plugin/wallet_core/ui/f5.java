package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class f5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f170235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f170236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f170237f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f170238g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170239h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(WalletOrderInfoNewUI walletOrderInfoNewUI, int i16, String str, String str2, String str3) {
        super(false);
        this.f170239h = walletOrderInfoNewUI;
        this.f170235d = i16;
        this.f170236e = str;
        this.f170237f = str2;
        this.f170238g = str3;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170239h;
        g0Var.c(22110, 1, walletOrderInfoNewUI.f169997q);
        int i16 = this.f170235d;
        if (i16 == 0) {
            String str = walletOrderInfoNewUI.f169997q;
            String str2 = this.f170236e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "finder_uri_username\uff1a%s, mTransactionId:%s", str2, str);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Hb(walletOrderInfoNewUI, str2, 16, com.tencent.mm.plugin.wallet_core.utils.a1.a(1));
            return;
        }
        String str3 = this.f170238g;
        String str4 = this.f170237f;
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "finder_uri_feedid\uff1a%s\uff0cfinder_uri_nonceid\uff1a%s", str4, str3);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "finder_uri_feedid\uff1a%s\uff0cfinder_uri_nonceid\uff1a%s\uff0cmTransactionId:%s ", str4, str3, walletOrderInfoNewUI.f169997q);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).vb(this.f170239h, this.f170237f, this.f170238g, false, 16, com.tencent.mm.plugin.wallet_core.utils.a1.a(1));
    }
}
