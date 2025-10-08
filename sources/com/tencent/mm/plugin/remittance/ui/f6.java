package com.tencent.mm.plugin.remittance.ui;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class f6 implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fDynamicCodeUI f148409d;

    public f6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI) {
        this.f148409d = remittanceF2fDynamicCodeUI;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI;
        String str2;
        if (str == null || (str2 = (remittanceF2fDynamicCodeUI = this.f148409d).f148089r) == null || !str.equals(str2)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fDynamicCodeUI", "cdnImageDownloadListener mchPhoto = %s notifyKey = %s", remittanceF2fDynamicCodeUI.f148089r, str);
        remittanceF2fDynamicCodeUI.runOnUiThread(new d6(this));
    }
}
