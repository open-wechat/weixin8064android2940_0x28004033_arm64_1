package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.os.Handler;
import com.tencent.mm.R;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class ac implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandXWebDownloadProxyUI f84287d;

    public ac(AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI) {
        this.f84287d = appBrandXWebDownloadProxyUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(366L, 2L, 1L, false);
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f84287d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "showNeedDownloadConfirmDialog, onClick, finishing[%b] destroyed[%b]", Boolean.valueOf(appBrandXWebDownloadProxyUI.isFinishing()), Boolean.valueOf(appBrandXWebDownloadProxyUI.activityHasDestroyed()));
        if (appBrandXWebDownloadProxyUI.isFinishing() || appBrandXWebDownloadProxyUI.activityHasDestroyed()) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(appBrandXWebDownloadProxyUI.getContext(), appBrandXWebDownloadProxyUI.getContext().getString(R.string.yv), appBrandXWebDownloadProxyUI.getContext().getString(R.string.se), true, true, null);
        appBrandXWebDownloadProxyUI.f84261f = r3VarP;
        r3VarP.setOnCancelListener(new zb(this));
        gg5.w3.f("XWebUpdater", "tryStartDownload, start check runtime update");
        ((eg5.h0) eg5.m0.f221258a).e(XWalkEnvironment.f321769c, null);
        Handler handler = new Handler();
        appBrandXWebDownloadProxyUI.f84262g = handler;
        xb xbVar = new xb(appBrandXWebDownloadProxyUI);
        appBrandXWebDownloadProxyUI.f84263h = xbVar;
        handler.postDelayed(xbVar, 20000L);
    }
}
