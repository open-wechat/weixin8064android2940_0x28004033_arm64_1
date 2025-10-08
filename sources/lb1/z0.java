package lb1;

import android.app.ProgressDialog;

/* loaded from: classes8.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297330d;

    public z0(ProgressDialog progressDialog) {
        this.f297330d = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f297330d.dismiss();
    }
}
