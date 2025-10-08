package pp4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import ji1.l0;

/* loaded from: classes13.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RequestFloatWindowPermissionDialog f329711d;

    public c0(RequestFloatWindowPermissionDialog requestFloatWindowPermissionDialog) {
        this.f329711d = requestFloatWindowPermissionDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RequestFloatWindowPermissionDialog requestFloatWindowPermissionDialog = this.f329711d;
        requestFloatWindowPermissionDialog.f179230g = true;
        l0 l0Var = RequestFloatWindowPermissionDialog.f179227i;
        if (l0Var != null) {
            l0Var.b();
            RequestFloatWindowPermissionDialog.f179227i = null;
        }
        f0 f0Var = RequestFloatWindowPermissionDialog.f179226h;
        if (f0Var != null) {
            f0Var.b(requestFloatWindowPermissionDialog);
            RequestFloatWindowPermissionDialog.f179226h.d();
        }
        requestFloatWindowPermissionDialog.finish();
    }
}
