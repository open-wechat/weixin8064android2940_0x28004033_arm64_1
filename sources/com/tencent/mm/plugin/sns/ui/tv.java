package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class tv implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv f160669d;

    public tv(rv rvVar) {
        this.f160669d = rvVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener$2");
        long jC = nt0.kc.c();
        String strL = pw3.x0.l();
        int itemId = menuItem.getItemId();
        kx3.b bVar = kx3.b.f294493a;
        rv rvVar = this.f160669d;
        if (itemId == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, strL, Long.valueOf(jC));
            SnsUserUI snsUserUI = rvVar.f160487k;
            int i17 = SnsUserUI.U;
            SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.V6();
            SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            bVar.a(false, dz3.d.f217574g.h(), 2);
        } else if (itemId == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 2, 2, strL, Long.valueOf(jC));
            SnsUserUI.T6(rvVar.f160487k).C(1, 3);
            bVar.a(false, dz3.d.f217573f.h(), 2);
        } else if (itemId == 8) {
            kx3.g.E(rvVar.f160487k.getContext());
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.g(rvVar.f160487k.getContext());
            bVar.a(false, dz3.d.f217577m.h(), 2);
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener$2");
    }
}
