package lb1;

import android.app.ProgressDialog;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f297244d;

    /* renamed from: e */
    public final /* synthetic */ k3 f297245e;

    /* renamed from: f */
    public final /* synthetic */ boolean f297246f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(ProgressDialog progressDialog, k3 k3Var, boolean z16) {
        super(1);
        this.f297244d = progressDialog;
        this.f297245e = k3Var;
        this.f297246f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kn5 kn5Var = (kn5) obj;
        this.f297244d.dismiss();
        k3 k3Var = this.f297245e;
        if (kn5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "getPhoneNumber SendVerifyCode cgi failed", null);
            com.tencent.mm.sdk.platformtools.x3.h(new n2(k3Var));
            k3.a(k3Var, "SendVerifyCode cgi fail");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "SendVerifyCode cgi success", null);
            com.tencent.mm.sdk.platformtools.x3.h(new o2(this.f297246f, k3Var, kn5Var));
        }
        return oh5.f0.f319900a;
    }
}
