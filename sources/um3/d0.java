package um3;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374343d;

    public d0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374343d = rtosWatchLoginUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ProgressDialog progressDialog = this.f374343d.f149265s;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }
}
