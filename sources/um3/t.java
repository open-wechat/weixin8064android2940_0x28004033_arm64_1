package um3;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374381d;

    public t(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374381d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374381d;
        ProgressDialog progressDialog = rtosWatchLoginUI.f149265s;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        rtosWatchLoginUI.f149265s = null;
    }
}
