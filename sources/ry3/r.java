package ry3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nr3.z2;

/* loaded from: classes4.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f350772d;

    public r(u uVar) {
        this.f350772d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$2");
        u uVar = this.f350772d;
        SnsInfo snsInfo = uVar.f350792e;
        if (snsInfo != null && snsInfo.isAdForbidAutoPlay()) {
            m2.j("MicroMsg.AdNormalSightDetailItem", "forbidAutoPlay", null);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
            uVar.o();
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$2");
            return;
        }
        if (u.l(uVar).t() || u.l(uVar).c0()) {
            u.l(uVar).H();
        } else {
            z2.f313937a.h(uVar.f350792e);
            u.l(uVar).z();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$2");
    }
}
