package com.tencent.mm.plugin.mall.ui;

import android.os.Bundle;

/* loaded from: classes4.dex */
public class u2 implements com.tencent.mm.plugin.wallet_core.utils.x1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallWalletUI f139726a;

    public u2(MallWalletUI mallWalletUI) {
        this.f139726a = mallWalletUI;
    }

    public void a(Bundle bundle) {
        int i16 = bundle.getInt("callbackEventType");
        MallWalletUI mallWalletUI = this.f139726a;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "refresh wallet data from pay settings", null);
            int i17 = MallWalletUI.f139539r;
            mallWalletUI.L6(false, true);
        } else {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletUI", "refresh wallet data from realname end", null);
            int i18 = MallWalletUI.f139539r;
            mallWalletUI.L6(false, true);
        }
    }
}
