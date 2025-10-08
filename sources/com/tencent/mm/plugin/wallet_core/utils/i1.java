package com.tencent.mm.plugin.wallet_core.utils;

import android.app.Dialog;
import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes3.dex */
public class i1 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f170871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Dialog dialog) {
        super(false);
        this.f170871d = dialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Dialog dialog = this.f170871d;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
