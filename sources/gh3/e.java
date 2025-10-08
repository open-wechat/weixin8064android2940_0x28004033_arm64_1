package gh3;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class e implements fh3.c0 {

    /* renamed from: a */
    public final /* synthetic */ ProgressDialog f247161a;

    public e(f fVar, ProgressDialog progressDialog) {
        this.f247161a = progressDialog;
    }

    @Override // fh3.c0
    public boolean a() {
        return false;
    }

    @Override // fh3.c0
    public void b() {
        ProgressDialog progressDialog = this.f247161a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
