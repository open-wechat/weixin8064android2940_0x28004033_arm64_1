package lb1;

import android.app.ProgressDialog;
import wq4.c00;

/* loaded from: classes8.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f297082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f297083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f297084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297085g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var, boolean z16, String str, ProgressDialog progressDialog) {
        super(1);
        this.f297082d = b1Var;
        this.f297083e = z16;
        this.f297084f = str;
        this.f297085g = progressDialog;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c00 c00Var = (c00) obj;
        StringBuilder sb6 = new StringBuilder("verifyCode success:");
        sb6.append(c00Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", sb6.toString(), null);
        b1 b1Var = this.f297082d;
        if (c00Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", "checkVerifyCode:%d", Integer.valueOf(c00Var.f396018d));
            com.tencent.mm.sdk.platformtools.x3.h(new x0(c00Var, b1Var, this.f297083e, this.f297084f));
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new y0(b1Var));
        }
        zc1.k0.b(new z0(this.f297085g));
        return oh5.f0.f319900a;
    }
}
