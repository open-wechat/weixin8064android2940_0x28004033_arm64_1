package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Context;
import com.tencent.mm.plugin.wallet_core.ui.ba;

/* loaded from: classes10.dex */
public class q3 implements ba {

    /* renamed from: a */
    public final /* synthetic */ WcPayRealnameVerifyMainUI f169462a;

    public q3(WcPayRealnameVerifyMainUI wcPayRealnameVerifyMainUI) {
        this.f169462a = wcPayRealnameVerifyMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public Context getContext() {
        return this.f169462a.getContext();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public int getShowAgreenRequestCode() {
        return 1;
    }
}
