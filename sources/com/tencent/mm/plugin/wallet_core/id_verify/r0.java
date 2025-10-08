package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.aa;

/* loaded from: classes10.dex */
public class r0 implements aa {

    /* renamed from: a */
    public final /* synthetic */ View f169463a;

    /* renamed from: b */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169464b;

    public r0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI, View view) {
        this.f169464b = switchRealnameVerifyModeUI;
        this.f169463a = view;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void agree(Intent intent) {
        View view = this.f169463a;
        SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI = this.f169464b;
        switchRealnameVerifyModeUI.onClickImp(view);
        switchRealnameVerifyModeUI.C = false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void cancel() {
        this.f169464b.B.f170147d = false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void nothing() {
        this.f169464b.onClickImp(this.f169463a);
    }
}
