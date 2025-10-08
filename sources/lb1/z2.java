package lb1;

import android.app.ProgressDialog;
import wq4.c00;

/* loaded from: classes8.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k3 f297333e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(ProgressDialog progressDialog, k3 k3Var) {
        super(1);
        this.f297332d = progressDialog;
        this.f297333e = k3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c00 c00Var = (c00) obj;
        this.f297332d.dismiss();
        k3 k3Var = this.f297333e;
        if (c00Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "getPhoneNumber checkVerifyCode cgi fail", null);
            k3.a(k3Var, "checkVerifyCode cgi fail");
            j2 j2Var = k3Var.f297203c;
            if (j2Var != null) {
                Long lValueOf = Long.valueOf(j2Var.f297194z);
                kotlin.jvm.internal.o.d(lValueOf);
                j2Var.f297194z = lValueOf.longValue() + 1;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new x2(k3Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "checkVerifyCode success", null);
            com.tencent.mm.sdk.platformtools.x3.h(new y2(k3Var, c00Var));
        }
        return oh5.f0.f319900a;
    }
}
