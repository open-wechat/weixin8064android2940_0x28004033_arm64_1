package lb1;

import android.app.ProgressDialog;
import android.content.res.Resources;
import wq4.c00;

/* loaded from: classes8.dex */
public final class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f297316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f297317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297318f;

    public x3(c00 c00Var, z3 z3Var, ProgressDialog progressDialog) {
        this.f297316d = c00Var;
        this.f297317e = z3Var;
        this.f297318f = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        c00 c00Var = this.f297316d;
        if (c00Var == null) {
            z3.d(this.f297317e, -1, "", "", "", "");
        } else {
            z3.d(this.f297317e, c00Var.f396018d, c00Var.f396019e, c00Var.f396020f, c00Var.f396022h, c00Var.f396023i);
        }
        this.f297318f.dismiss();
    }
}
