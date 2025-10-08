package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class p6 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68559a;

    public p6(PaylistAAUI paylistAAUI) {
        this.f68559a = paylistAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        PaylistAAUI paylistAAUI = this.f68559a;
        PaylistAAUI.b7(paylistAAUI);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 10, Integer.valueOf(paylistAAUI.R));
    }
}
