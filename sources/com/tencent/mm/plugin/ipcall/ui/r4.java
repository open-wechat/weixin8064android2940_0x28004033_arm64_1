package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.plugin.ipcall.ui.IPCallShareCouponUI;
import nt0.n8;

/* loaded from: classes10.dex */
public class r4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI.AnonymousClass1 f134521d;

    public r4(IPCallShareCouponUI.AnonymousClass1 anonymousClass1) {
        this.f134521d = anonymousClass1;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue = ((Boolean) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IPCALL_RECHARGE_SHOW_REDDOT_BOOLEAN, Boolean.FALSE)).booleanValue();
        IPCallShareCouponUI.AnonymousClass1 anonymousClass1 = this.f134521d;
        if (zBooleanValue) {
            IPCallShareCouponUI.this.f134219g.setVisibility(0);
        } else {
            IPCallShareCouponUI.this.f134219g.setVisibility(8);
        }
        IPCallShareCouponUI.this.f134218f.setText((String) n8.b().q().m(com.tencent.mm.storage.y2.USERFINO_IPCALL_RECHARGE_STRING, ""));
        IPCallShareCouponUI.this.f134221i.setText((String) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IPCALL_PACKAGE_PURCHASE_STRING, ""));
    }
}
