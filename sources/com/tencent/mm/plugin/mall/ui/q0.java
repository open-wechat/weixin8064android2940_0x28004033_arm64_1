package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.view.View;
import wq4.nt6;

/* loaded from: classes10.dex */
public class q0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ nt6 f139692d;

    /* renamed from: e */
    public final /* synthetic */ MallIndexOSUIv2 f139693e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(MallIndexOSUIv2 mallIndexOSUIv2, nt6 nt6Var) {
        super(false);
        this.f139693e = mallIndexOSUIv2;
        this.f139692d = nt6Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        String strB = yy0.j1.b(this.f139692d.f406014f);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        MallIndexOSUIv2 mallIndexOSUIv2 = this.f139693e;
        g0Var.c(13867, strB, Integer.valueOf(mallIndexOSUIv2.f139494r));
        if (strB.equals("wxpay://bizmall/hk_offlinepay")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexOSUIv2", "click native hk offlinepay url", null);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startHKOfflinePrePay(mallIndexOSUIv2.getContext(), 1);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strB);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("pay_channel", 1);
        intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
        com.tencent.mm.wallet_core.ui.r1.W(mallIndexOSUIv2.getContext(), intent);
    }
}
