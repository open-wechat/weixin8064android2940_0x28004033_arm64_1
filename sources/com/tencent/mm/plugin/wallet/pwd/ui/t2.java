package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes10.dex */
public class t2 {

    /* renamed from: a */
    public String f169058a;

    /* renamed from: b */
    public String f169059b;

    /* renamed from: c */
    public String f169060c;

    /* renamed from: d */
    public String f169061d;

    /* renamed from: e */
    public String f169062e;

    /* renamed from: f */
    public String f169063f;

    /* renamed from: g */
    public String f169064g;

    /* renamed from: h */
    public int f169065h;

    /* renamed from: i */
    public final /* synthetic */ WalletSecuritySettingUI f169066i;

    public t2(WalletSecuritySettingUI walletSecuritySettingUI, Context context) {
        this.f169066i = walletSecuritySettingUI;
    }

    public final String a(String str, String str2) {
        return Uri.parse(this.f169064g).buildUpon().appendQueryParameter(str, str2).build().toString();
    }

    public String b() {
        int i16 = this.f169065h;
        return i16 == 0 ? a("qqpimsecurestatus", "not_installed") : i16 == 2 ? a("qqpimsecurestatus", "runing") : i16 == 1 ? a("qqpimsecurestatus", "not_run") : a("qqpimsecurestatus", "not_run");
    }
}
