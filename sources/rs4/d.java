package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppInstallerUI;

/* loaded from: classes9.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppInstallerUI f349251d;

    public d(AppInstallerUI appInstallerUI) {
        this.f349251d = appInstallerUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppInstallerUI appInstallerUI = this.f349251d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = appInstallerUI.f181828f;
        if (g0Var != null && g0Var.isShowing()) {
            appInstallerUI.f181828f.dismiss();
        }
        w0.f349337a.l(2, true);
        if (appInstallerUI.f181832m == 2) {
            o0.h(appInstallerUI, 4, 0);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 74L, 1L, true);
        o0.f();
        appInstallerUI.finish();
    }
}
