package com.tencent.mm.plugin.wallet.pwd.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.ui.base.preference.IconPreference;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class o2 implements d30.l0 {

    /* renamed from: a */
    public final /* synthetic */ IconPreference f169028a;

    /* renamed from: b */
    public final /* synthetic */ WalletSecuritySettingUI f169029b;

    public o2(WalletSecuritySettingUI walletSecuritySettingUI, IconPreference iconPreference) {
        this.f169029b = walletSecuritySettingUI;
        this.f169028a = iconPreference;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSecuritySettingUI", "icon url: %s", str);
        WalletSecuritySettingUI walletSecuritySettingUI = this.f169029b;
        this.f169028a.T = new BitmapDrawable(walletSecuritySettingUI.getContext().getResources(), bitmap);
        ((HashMap) walletSecuritySettingUI.f168940w).remove(str);
    }
}
