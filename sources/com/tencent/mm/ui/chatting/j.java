package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189636d;

    public j(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f189636d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AppAttachNewDownloadUI.S1;
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f189636d;
        if (appAttachNewDownloadUI.z7()) {
            com.tencent.mm.pluginsdk.model.app.d dVarT6 = appAttachNewDownloadUI.T6();
            if (dVarT6 != null) {
                appAttachNewDownloadUI.W6(false);
                dVarT6.field_status = 101;
                dVarT6.field_lastModifyTime = nt0.kc.e();
                com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarT6, new String[0]);
            }
            ((bf3.e) ((jp1.s) bv4.n0.c(jp1.s.class))).da(appAttachNewDownloadUI.f186492w.P0(), appAttachNewDownloadUI.f186492w.G0(), true, appAttachNewDownloadUI.f186492w.getCreateTime());
            appAttachNewDownloadUI.f186482r = new oh3.l0(appAttachNewDownloadUI.f186488u, appAttachNewDownloadUI.f186492w.V0(), appAttachNewDownloadUI.f186484s, appAttachNewDownloadUI.f186497y);
            nt0.n8.e().g(appAttachNewDownloadUI.f186482r);
            ep4.h.f223017a.d(appAttachNewDownloadUI.f186492w, appAttachNewDownloadUI.B);
        }
        appAttachNewDownloadUI.v7(false);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
