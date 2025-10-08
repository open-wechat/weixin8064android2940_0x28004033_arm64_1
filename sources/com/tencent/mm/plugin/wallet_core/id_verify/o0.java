package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Context;
import com.tencent.mm.plugin.wallet_core.ui.ba;

/* loaded from: classes10.dex */
public class o0 implements ba {

    /* renamed from: a */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169431a;

    public o0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI) {
        this.f169431a = switchRealnameVerifyModeUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public Context getContext() {
        return this.f169431a;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public int getShowAgreenRequestCode() {
        return 1;
    }
}
