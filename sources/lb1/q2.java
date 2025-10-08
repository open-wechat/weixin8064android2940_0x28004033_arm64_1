package lb1;

import android.app.ProgressDialog;

/* loaded from: classes8.dex */
public final class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f297251d;

    public q2(ProgressDialog progressDialog) {
        this.f297251d = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f297251d.dismiss();
    }
}
