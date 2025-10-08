package p05;

import android.app.ProgressDialog;
import nt0.n9;

/* loaded from: classes7.dex */
public class r implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f323628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f323629e;

    public r(u uVar, ProgressDialog progressDialog) {
        this.f323629e = uVar;
        this.f323628d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f323629e.f323638g;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f323628d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
