package ry3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nr3.z2;

/* loaded from: classes4.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f350825d;

    public y(d0 d0Var) {
        this.f350825d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$3");
        d0 d0Var = this.f350825d;
        SnsInfo snsInfo = d0Var.f350792e;
        if (snsInfo != null && snsInfo.isAdForbidAutoPlay()) {
            m2.j("MicroMsg.CardAdDetailItemView", "forbidAutoPlay", null);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            d0Var.p();
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$3");
            return;
        }
        if (d0Var.X.t() || d0Var.X.c0()) {
            d0Var.X.H();
        } else {
            z2.f313937a.h(d0Var.f350792e);
            d0Var.X.z();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$3");
    }
}
