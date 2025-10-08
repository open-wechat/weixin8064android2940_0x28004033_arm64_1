package lb1;

import android.app.ProgressDialog;
import android.content.res.Resources;
import wq4.c00;

/* loaded from: classes8.dex */
public final class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f297289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f297290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297291f;

    public v3(c00 c00Var, z3 z3Var, ProgressDialog progressDialog) {
        this.f297289d = c00Var;
        this.f297290e = z3Var;
        this.f297291f = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        c00 c00Var = this.f297289d;
        if (c00Var == null) {
            z3.d(this.f297290e, -1, "", "", "", "");
        } else {
            z3.d(this.f297290e, c00Var.f396018d, c00Var.f396019e, c00Var.f396020f, c00Var.f396022h, c00Var.f396023i);
        }
        this.f297291f.dismiss();
    }
}
