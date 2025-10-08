package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ba implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oa f158143d;

    public ba(oa oaVar) {
        this.f158143d = oaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$8");
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        if (o3VarFa != null) {
            oa oaVar = this.f158143d;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(oa.k(oaVar).clickActionInfo.M)) {
                com.tencent.mm.sdk.platformtools.x3.h(new aa(this, o3VarFa.n(oa.k(oaVar).clickActionInfo.M, true)));
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$8");
    }
}
