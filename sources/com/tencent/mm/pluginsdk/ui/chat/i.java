package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.PanelDynamicEnterActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.PanelEnterActionStruct;
import com.tencent.mm.ui.base.MMFlipper;

/* loaded from: classes7.dex */
public class i implements tw4.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppPanel f180042a;

    public i(AppPanel appPanel) {
        this.f180042a = appPanel;
    }

    @Override // tw4.z1
    public void a(int i16, int i17, boolean z16) {
        AppPanel appPanel = this.f180042a;
        appPanel.f179651q.setSelectedDot(i17);
        if (appPanel.getVisibility() != 0 || i16 == -1 || i16 == i17 || !z16) {
            return;
        }
        int size = appPanel.A.f179840j.f180351a ? appPanel.f179655u + appPanel.R.size() : appPanel.f179655u;
        PanelDynamicEnterActionStruct panelDynamicEnterActionStruct = new PanelDynamicEnterActionStruct();
        panelDynamicEnterActionStruct.f56913d = 1L;
        panelDynamicEnterActionStruct.f56914e = 0L;
        StringBuilder sb6 = new StringBuilder();
        for (int i18 = 0; i18 < appPanel.getAppPanelUnCertainEnterArrayList().size(); i18++) {
            int i19 = appPanel.f179660z + size + 1;
            int i26 = appPanel.f179658x;
            int i27 = i19 / i26;
            if (i19 % i26 <= 0) {
                i27--;
            }
            if (i27 < 0) {
                i27 = 0;
            }
            if (i16 == i27) {
                sb6.append(appPanel.getAppPanelUnCertainEnterArrayList().get(i18).Z1);
                sb6.append("|");
            }
        }
        panelDynamicEnterActionStruct.f56915f = panelDynamicEnterActionStruct.b("AppList", sb6.toString(), true);
        panelDynamicEnterActionStruct.k();
        int iK = appPanel.k(14);
        if (iK != -1 && iK == appPanel.getCurScreen()) {
            j4 j4Var = appPanel.f179647m;
            String strC = j4Var == null ? "" : j4Var.c();
            PanelEnterActionStruct panelEnterActionStruct = new PanelEnterActionStruct();
            panelEnterActionStruct.f56916d = panelEnterActionStruct.b("RoomName", strC, true);
            panelEnterActionStruct.f56917e = 0L;
            panelEnterActionStruct.f56918f = panelEnterActionStruct.b("AppList", "19", true);
            panelEnterActionStruct.f56919g = iK + 1;
            panelEnterActionStruct.k();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "scroll to show page %s", Integer.valueOf(i17));
        int iK2 = appPanel.k(15);
        if (i17 == iK2 && appPanel.A.A.f180351a) {
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).ga(iK2 + 1);
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).ya(1, appPanel.f179642e, appPanel.f179643f, null);
        }
        MMFlipper mMFlipper = appPanel.f179650p;
        if (mMFlipper != null) {
            mMFlipper.announceForAccessibility(appPanel.f179648n.getString(R.string.bmd, String.valueOf(i17 + 1)));
        }
    }
}
