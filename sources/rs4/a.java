package rs4;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppInstallerUI;
import tw4.e1;

/* loaded from: classes9.dex */
public class a implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppInstallerUI f349242d;

    public a(AppInstallerUI appInstallerUI) {
        this.f349242d = appInstallerUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AppInstallerUI appInstallerUI = this.f349242d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = appInstallerUI.f181828f;
        if (g0Var != null && g0Var.isShowing()) {
            appInstallerUI.f181828f.dismiss();
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = appInstallerUI.f181829g;
        if (g0Var2 == null || !g0Var2.isShowing()) {
            appInstallerUI.f181829g = e1.k(appInstallerUI, R.string.aq_, R.string.f46545yv, R.string.aqa, R.string.bkw, false, new d(appInstallerUI), new e(appInstallerUI));
        }
    }
}
