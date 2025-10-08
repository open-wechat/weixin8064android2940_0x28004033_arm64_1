package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class x implements n04.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f350813a;

    public x(d0 d0Var) {
        this.f350813a = d0Var;
    }

    @Override // n04.w
    public void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$2");
        StringBuilder sb6 = new StringBuilder("timelineVideoView setUICallback onDestroy, the tlId is ");
        sb6.append(str);
        sb6.append(", the timelineId is ");
        d0 d0Var = this.f350813a;
        sb6.append(d0Var.f350791d.Id);
        m2.s("MicroMsg.CardAdDetailItemView", sb6.toString(), null);
        if (!x8.K0(str) && str.equals(d0Var.f350791d.Id)) {
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            d0Var.f350689p1 = false;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$2");
    }
}
