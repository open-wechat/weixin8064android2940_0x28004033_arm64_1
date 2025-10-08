package lb1;

import android.app.ProgressDialog;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f297279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(b1 b1Var, ProgressDialog progressDialog) {
        super(1);
        this.f297279d = b1Var;
        this.f297280e = progressDialog;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kn5 kn5Var = (kn5) obj;
        StringBuilder sb6 = new StringBuilder("sendSms success");
        sb6.append(kn5Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", sb6.toString(), null);
        b1 b1Var = this.f297279d;
        if (kn5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", "sendSms:%d", Integer.valueOf(kn5Var.f403292d));
            com.tencent.mm.sdk.platformtools.x3.h(new r0(kn5Var, b1Var));
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new s0(b1Var));
        }
        zc1.k0.b(new t0(this.f297280e));
        return oh5.f0.f319900a;
    }
}
