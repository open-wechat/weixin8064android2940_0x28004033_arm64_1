package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class u0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WecoinIapUI f171178d;

    public u0(WecoinIapUI wecoinIapUI) {
        this.f171178d = wecoinIapUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        WecoinIapUI wecoinIapUI = this.f171178d;
        m2.j("MicroMsg.WecoinIapUI", "showLoadingDialog onCancel currentScene: %d", Integer.valueOf(wecoinIapUI.f171091i));
        eg4.f fVarA = wecoinIapUI.f171091i == wecoinIapUI.f171090h ? eg4.f.a(7) : eg4.f.a(1);
        Intent intent = new Intent();
        intent.putExtra("key_err_code", fVarA.f221201a);
        intent.putExtra("key_err_msg", fVarA.f221202b);
        wecoinIapUI.setResult(-1, intent);
        wecoinIapUI.finish();
    }
}
