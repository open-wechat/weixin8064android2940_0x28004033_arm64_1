package lb1;

import android.app.ProgressDialog;
import android.content.res.Resources;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn5 f297275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f297276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297277f;

    public t3(kn5 kn5Var, z3 z3Var, ProgressDialog progressDialog) {
        this.f297275d = kn5Var;
        this.f297276e = z3Var;
        this.f297277f = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        z3 z3Var = this.f297276e;
        kn5 kn5Var = this.f297275d;
        if (kn5Var == null) {
            z3.b(z3Var, -1);
        } else {
            z3.b(z3Var, kn5Var.f403292d);
        }
        z3Var.f297345r.b();
        this.f297277f.dismiss();
    }
}
