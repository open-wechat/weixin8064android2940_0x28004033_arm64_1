package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class n extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.r0 f143877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143878e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(OfflineAlertView offlineAlertView, rf4.r0 r0Var) {
        super(false);
        this.f143878e = offlineAlertView;
        this.f143877d = r0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        rf4.r0 r0Var = this.f143877d;
        int i16 = r0Var.f345107b;
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(this.f143878e.getContext(), r0Var.f345110e, true);
        } else if (i16 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(r0Var.f345108c, r0Var.f345109d, 0, 1000);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20258, 2);
    }
}
