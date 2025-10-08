package um3;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class f0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374347d;

    public f0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374347d = rtosWatchLoginUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ProgressDialog progressDialog = this.f374347d.f149265s;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }
}
