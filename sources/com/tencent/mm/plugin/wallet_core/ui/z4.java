package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class z4 extends com.tencent.mm.wallet_core.h {

    /* renamed from: d */
    public String f170789d;

    /* renamed from: e */
    public String f170790e;

    /* renamed from: f */
    public String f170791f;

    /* renamed from: g */
    public int f170792g;

    @Override // com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletJSApiVerifyCodeProcess", "start WalletJSApiVerifyCodeProcess", null);
        this.f170789d = bundle.getString("key_relation_key");
        this.f170790e = bundle.getString("key_pwd1");
        this.f170791f = bundle.getString("key_jsapi_token");
        this.f170792g = bundle.getInt("key_verify_scene");
        B(activity, WalletVerifyCodeUI.class, bundle);
        return this;
    }

    @Override // com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return null;
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletJSApiVerifyCodeProcess", "end WalletJSApiVerifyCodeProcess", null);
        if (this.f170792g == 8) {
            k(activity, "wallet", ".pay.ui.WalletLoanRepaymentUI", -1, null, false);
        } else {
            h(activity, WalletCheckPwdUI.class, -1, null, false);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, w95.b0 b0Var) {
        return new y4(this, mMActivity, b0Var, b0Var, mMActivity);
    }

    @Override // com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return false;
    }
}
