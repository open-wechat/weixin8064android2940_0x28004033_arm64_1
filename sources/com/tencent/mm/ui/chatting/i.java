package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189597d;

    public i(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f189597d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f189597d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp roundProgressBar downloadAppAttachScene[%s]", appAttachNewDownloadUI.f186482r);
        oh3.l0 l0Var = appAttachNewDownloadUI.f186482r;
        if (l0Var != null) {
            l0Var.P(appAttachNewDownloadUI);
            rg0.j1.d().d(appAttachNewDownloadUI.f186482r);
            appAttachNewDownloadUI.f186482r = null;
            appAttachNewDownloadUI.p7(15, -1);
        } else {
            com.tencent.mm.pluginsdk.model.app.d dVarT6 = appAttachNewDownloadUI.T6();
            if (dVarT6 != null) {
                long j16 = dVarT6.field_status;
                if (j16 != 199) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp roundProgressBar onClick but scene is null and set status[%d] paused", Long.valueOf(j16));
                    dVarT6.field_status = 102L;
                    dVarT6.field_lastModifyTime = nt0.kc.e();
                    com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarT6, new String[0]);
                    appAttachNewDownloadUI.p7(15, -1);
                }
            }
            ep4.h.f223017a.a(appAttachNewDownloadUI.f186492w);
        }
        appAttachNewDownloadUI.v7(false);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
