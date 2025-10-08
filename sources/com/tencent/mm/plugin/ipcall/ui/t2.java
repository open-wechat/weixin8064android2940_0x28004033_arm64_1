package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes.dex */
public class t2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallMyGiftCardUI f134536d;

    public t2(IPCallMyGiftCardUI iPCallMyGiftCardUI) {
        this.f134536d = iPCallMyGiftCardUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        IPCallMyGiftCardUI iPCallMyGiftCardUI = this.f134536d;
        try {
            if (iPCallMyGiftCardUI.f134170i != null) {
                n8.e().d(iPCallMyGiftCardUI.f134170i);
            }
            iPCallMyGiftCardUI.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallMyGiftCardUI", "cancel getProductListScene error: %s", e16.getMessage());
        }
    }
}
