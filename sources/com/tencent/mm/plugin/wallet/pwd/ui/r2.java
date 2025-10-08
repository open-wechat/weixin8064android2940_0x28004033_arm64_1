package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f169050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f169051e;

    public r2(s2 s2Var, boolean z16) {
        this.f169051e = s2Var;
        this.f169050d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        t2 t2Var = this.f169051e.f169055d;
        WalletSecuritySettingUI walletSecuritySettingUI = t2Var.f169066i;
        t2 t2Var2 = walletSecuritySettingUI.f168936s;
        if (t2Var2 == null) {
            return;
        }
        if (this.f169050d) {
            t2Var.f169065h = 2;
        } else {
            t2Var.f169065h = 1;
        }
        int i16 = t2Var2.f169065h;
        String str = i16 == 0 ? t2Var2.f169061d : i16 == 1 ? t2Var2.f169062e : i16 == 3 ? null : t2Var2.f169063f;
        if (!x8.K0(str)) {
            walletSecuritySettingUI.f168929i.P(str);
        }
        ((com.tencent.mm.ui.base.preference.h0) walletSecuritySettingUI.f168926f).notifyDataSetChanged();
    }
}
