package gh3;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class b implements fh3.c0 {

    /* renamed from: a */
    public final /* synthetic */ ProgressDialog f247137a;

    public b(c cVar, ProgressDialog progressDialog) {
        this.f247137a = progressDialog;
    }

    @Override // fh3.c0
    public boolean a() {
        return false;
    }

    @Override // fh3.c0
    public void b() {
        this.f247137a.dismiss();
    }
}
