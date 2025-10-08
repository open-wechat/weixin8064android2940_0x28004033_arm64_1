package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.mm.wallet_core.ui.z1;
import dl.jx;

/* loaded from: classes10.dex */
public class b0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Orders.DeductShowInfo f168732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletPayDeductUI f168733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(WalletPayDeductUI walletPayDeductUI, Orders.DeductShowInfo deductShowInfo) {
        super(false);
        this.f168733e = walletPayDeductUI;
        this.f168732d = deductShowInfo;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Orders.DeductShowInfo deductShowInfo = this.f168732d;
        m2.j("MicroMsg.WalletPayDeductUI", "click link_type: %s", Integer.valueOf(deductShowInfo.f169706f));
        int i16 = deductShowInfo.f169706f;
        if (i16 == 1) {
            if (x8.K0(deductShowInfo.f169709i)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", deductShowInfo.f169709i);
            intent.putExtra("showShare", false);
            r1.W(this.f168733e.getContext(), intent);
            return;
        }
        if (i16 == 2) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str = deductShowInfo.f169707g;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            String str2 = deductShowInfo.f169708h;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            jxVar.f213337b = str2;
            jxVar.f213339d = 1097;
            jxVar.f213338c = 0;
            startAppBrandUIFromOuterEvent.e();
        }
    }
}
