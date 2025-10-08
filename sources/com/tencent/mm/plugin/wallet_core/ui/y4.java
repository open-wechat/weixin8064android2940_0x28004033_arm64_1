package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class y4 extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w95.b0 f170774c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f170775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z4 f170776e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(z4 z4Var, MMActivity mMActivity, w95.b0 b0Var, w95.b0 b0Var2, MMActivity mMActivity2) {
        super(mMActivity, b0Var);
        this.f170776e = z4Var;
        this.f170774c = b0Var2;
        this.f170775d = mMActivity2;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        if (objArr.length != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletJSApiVerifyCodeProcess", "arguments is error", null);
            return false;
        }
        rf4.z0 z0Var = (rf4.z0) objArr[1];
        z4 z4Var = this.f170776e;
        z0Var.f345196d = z4Var.f170791f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletJSApiVerifyCodeProcess", "do NetSceneTenpayVerifySmsByPasswd", null);
        this.f170774c.d(new jf4.i0(z0Var, z4Var.f170789d), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            if (!(n1Var instanceof jf4.i0)) {
                return n1Var instanceof jf4.y;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletJSApiVerifyCodeProcess", "send sms succ", null);
            z4 z4Var = this.f170776e;
            Bundle bundle = z4Var.f200444c;
            bundle.putString("key_jsapi_token", ((jf4.i0) n1Var).f279695d);
            z4Var.f(this.f170775d, bundle);
            return true;
        }
        if (n1Var instanceof jf4.i0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletJSApiVerifyCodeProcess", "send sms fail,errType=" + i16 + ",errCode=" + i17 + ",errMsg=" + str, null);
        }
        return false;
    }

    @Override // w95.g
    public boolean f(Object... objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletJSApiVerifyCodeProcess", "resend sms", null);
        z4 z4Var = this.f170776e;
        this.f170774c.d(new jf4.y(z4Var.f170790e, z4Var.f170791f, true), true);
        return true;
    }
}
