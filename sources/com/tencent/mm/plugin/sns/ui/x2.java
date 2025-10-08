package com.tencent.mm.plugin.sns.ui;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlipView f161618d;

    public x2(FlipView flipView) {
        this.f161618d = flipView;
    }

    @Override // java.lang.Runnable
    public void run() {
        q84 cntMedia;
        SnsInfo snsInfoE1;
        FlipView flipView = this.f161618d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$2");
        try {
            cntMedia = flipView.getCntMedia();
            snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(flipView.getSnsId());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FlipView", th6, "[-] Exception was thrown when report.", new Object[0]);
        }
        if (snsInfoE1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "[-] Fail to get snsInfo. snsId:%s", Long.valueOf(flipView.getSnsId()));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$2");
            return;
        }
        String strL = com.tencent.mm.plugin.sns.model.i1.l(cntMedia);
        if (strL == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "[-] Fail to get path of media obj. snsLocalId:%s, snsId:%s, username:%s", snsInfoE1.getLocalid(), snsInfoE1.getSnsId(), snsInfoE1.getUserName());
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$2");
            return;
        }
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(strL);
        if (optionsJ0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "[-] Fail to get bmp opts of media obj. snsLocalId:%s, snsId:%s, username:%s", snsInfoE1.getLocalid(), snsInfoE1.getSnsId(), snsInfoE1.getUserName());
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$2");
            return;
        }
        String[] strArrXh = xc3.r.INSTANCE.xh(strL);
        String str = strArrXh != null ? strArrXh[0] : "";
        com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.IMAGE, null);
        u0Var.f51194b = snsInfoE1.getUserName();
        u0Var.f51196d = snsInfoE1.field_snsId;
        u0Var.f51198f = cntMedia.f408102g;
        u0Var.f51199g = optionsJ0.outWidth;
        u0Var.f51200h = optionsJ0.outHeight;
        u0Var.f51201i = cntMedia.f408104i;
        u0Var.f51205m = rj.k.e(strL);
        u0Var.f51206n = str;
        com.tencent.mm.app.v0.a(u0Var);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$2");
    }
}
