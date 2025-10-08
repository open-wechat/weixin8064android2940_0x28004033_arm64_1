package com.tencent.mm.plugin.offline.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes4.dex */
public class y extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(OfflineAlertView offlineAlertView, View view) {
        super(false);
        this.f143957d = view;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Intent intent = new Intent();
        intent.putExtra("wallet_lock_jsapi_scene", 2);
        if (com.tencent.mm.wallet_core.b.a().e()) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startPaySecurityUseCase(2, null);
        } else {
            oq4.l.j(this.f143957d.getContext(), "wallet", ".pwd.ui.WalletSecuritySettingUI", intent, null);
        }
    }
}
