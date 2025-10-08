package lb1;

import android.app.ProgressDialog;

/* loaded from: classes8.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297270d;

    public t0(ProgressDialog progressDialog) {
        this.f297270d = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f297270d.dismiss();
    }
}
