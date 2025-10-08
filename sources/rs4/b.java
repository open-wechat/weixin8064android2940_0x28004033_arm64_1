package rs4;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppInstallerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import tw4.e1;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppInstallerUI f349244d;

    public b(AppInstallerUI appInstallerUI) {
        this.f349244d = appInstallerUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppInstallerUI appInstallerUI = this.f349244d;
        if (appInstallerUI.f181832m == 2) {
            o0.h(appInstallerUI, 3, 0);
        }
        String strC = com.tencent.mm.sandbox.monitor.l.c(appInstallerUI.f181830h, false);
        if (strC != null) {
            w0.f349337a.l(1, true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 72L, 1L, true);
            appInstallerUI.getClass();
            new q3().postDelayed(new c(appInstallerUI, strC), 300L);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 73L, 1L, true);
        m2.e("MicroMsg.AppInstallerUI", "pack not found!", null);
        e1.S(appInstallerUI, appInstallerUI.getString(R.string.f49156k35));
        o0.a();
        appInstallerUI.finish();
    }
}
