package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class l extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.p0 f143855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(OfflineAlertView offlineAlertView, rf4.p0 p0Var) {
        super(false);
        this.f143856e = offlineAlertView;
        this.f143855d = p0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f143856e.a();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18930, Integer.valueOf(this.f143855d.f345089a), 2);
    }
}
