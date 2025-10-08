package lb1;

import android.app.ProgressDialog;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k3 f297272d;

    /* renamed from: e */
    public final /* synthetic */ ProgressDialog f297273e;

    /* renamed from: f */
    public final /* synthetic */ boolean f297274f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(k3 k3Var, ProgressDialog progressDialog, boolean z16) {
        super(1);
        this.f297272d = k3Var;
        this.f297273e = progressDialog;
        this.f297274f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kn5 kn5Var = (kn5) obj;
        zc1.k0.b(new q2(this.f297273e));
        k3 k3Var = this.f297272d;
        if (kn5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "getPhoneNumber SendVerifyCode cgi failed", null);
            k3.a(k3Var, "SendVerifyCode cgi fail");
            com.tencent.mm.sdk.platformtools.x3.h(new r2(k3Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "SendVerifyCode cgi success", null);
            com.tencent.mm.sdk.platformtools.x3.h(new s2(this.f297274f, k3Var, kn5Var));
        }
        return oh5.f0.f319900a;
    }
}
