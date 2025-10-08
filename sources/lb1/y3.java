package lb1;

import android.app.ProgressDialog;
import wq4.c00;

/* loaded from: classes8.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f297329e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(ProgressDialog progressDialog, z3 z3Var) {
        super(1);
        this.f297328d = progressDialog;
        this.f297329e = z3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z3 z3Var = this.f297329e;
        ProgressDialog progressDialog = this.f297328d;
        zc1.k0.b(new x3((c00) obj, z3Var, progressDialog));
        progressDialog.dismiss();
        return oh5.f0.f319900a;
    }
}
