package pp4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;

/* loaded from: classes13.dex */
public class d0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ RequestFloatWindowPermissionDialog f329712d;

    public d0(RequestFloatWindowPermissionDialog requestFloatWindowPermissionDialog) {
        this.f329712d = requestFloatWindowPermissionDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        RequestFloatWindowPermissionDialog requestFloatWindowPermissionDialog = this.f329712d;
        if (requestFloatWindowPermissionDialog.f179230g) {
            return;
        }
        f0 f0Var = RequestFloatWindowPermissionDialog.f179226h;
        if (f0Var != null) {
            f0Var.b(requestFloatWindowPermissionDialog);
            RequestFloatWindowPermissionDialog.f179226h.d();
        }
        requestFloatWindowPermissionDialog.finish();
    }
}
