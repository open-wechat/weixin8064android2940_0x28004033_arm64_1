package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class i8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ Context f170307d;

    /* renamed from: e */
    public final /* synthetic */ Orders f170308e;

    /* renamed from: f */
    public final /* synthetic */ n8 f170309f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(n8 n8Var, Context context, Orders orders) {
        super(false);
        this.f170309f = n8Var;
        this.f170307d = context;
        this.f170308e = orders;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        n8 n8Var = this.f170309f;
        n8Var.f170507y.setVisibility(8);
        PayInfo payInfo = n8Var.X;
        com.tencent.mm.wallet_core.model.a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 12, "");
        m4.d(this.f170307d, this.f170308e, n8Var.H.f169635d, new h8(this), null);
    }
}
