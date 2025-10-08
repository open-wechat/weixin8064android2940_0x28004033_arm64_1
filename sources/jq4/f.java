package jq4;

import android.app.ProgressDialog;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f282307d;

    public f(h hVar) {
        this.f282307d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProgressDialog progressDialog;
        if (a.f282296e == this.f282307d.f282326x || (progressDialog = this.f282307d.f282313h) == null) {
            return;
        }
        progressDialog.show();
    }
}
