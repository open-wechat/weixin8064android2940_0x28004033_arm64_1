package lb1;

import android.app.ProgressDialog;
import android.content.res.Resources;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn5 f297258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f297259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297260f;

    public r3(kn5 kn5Var, z3 z3Var, ProgressDialog progressDialog) {
        this.f297258d = kn5Var;
        this.f297259e = z3Var;
        this.f297260f = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        z3 z3Var = this.f297259e;
        kn5 kn5Var = this.f297258d;
        if (kn5Var == null) {
            z3.b(z3Var, -1);
        } else {
            z3.b(z3Var, kn5Var.f403292d);
        }
        z3Var.f297345r.b();
        this.f297260f.dismiss();
    }
}
