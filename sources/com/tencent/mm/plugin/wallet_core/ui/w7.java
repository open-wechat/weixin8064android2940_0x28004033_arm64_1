package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class w7 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PayInfo f170735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f170736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n8 f170737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(PayInfo payInfo, View.OnClickListener onClickListener, n8 n8Var) {
        super(false);
        this.f170735d = payInfo;
        this.f170736e = onClickListener;
        this.f170737f = n8Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        n8.f170485l1.put(this.f170735d.f181654m, Boolean.TRUE);
        this.f170736e.onClick(view);
        if (this.f170737f.f170506x0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14530, 2);
        }
    }
}
