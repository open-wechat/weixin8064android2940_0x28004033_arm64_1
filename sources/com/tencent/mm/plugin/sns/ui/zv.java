package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class zv implements xk {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bw f161840a;

    public zv(bw bwVar) {
        this.f161840a = bwVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xk
    public final void G(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onNetWorkChange", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager$init$1");
        z04.b bVar = z04.b.f440987a;
        SnsMethodCalculate.markStartTimeMs("access$getSnsNetworkMgr$p", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        bw bwVar = this.f161840a;
        yk ykVar = bwVar.f158244a;
        SnsMethodCalculate.markEndTimeMs("access$getSnsNetworkMgr$p", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        boolean zA = bVar.a(ykVar);
        SnsMethodCalculate.markStartTimeMs("access$setSnsAutoPlay$p", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        bwVar.f158245b = zA;
        SnsMethodCalculate.markEndTimeMs("access$setSnsAutoPlay$p", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        SnsMethodCalculate.markEndTimeMs("onNetWorkChange", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager$init$1");
    }
}
