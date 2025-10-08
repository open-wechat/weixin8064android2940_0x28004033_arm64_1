package pq3;

import com.tencent.mm.autogen.events.GetSnsTimeLineObjectEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class m2 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public String f330013d;

    /* renamed from: e, reason: collision with root package name */
    public SnsInfo f330014e;

    public m2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
        GetSnsTimeLineObjectEvent getSnsTimeLineObjectEvent = (GetSnsTimeLineObjectEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetSnsObjectDetailListener", "GetSnsTimeLineObjectEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
        } else if (getSnsTimeLineObjectEvent instanceof GetSnsTimeLineObjectEvent) {
            this.f330013d = getSnsTimeLineObjectEvent.f51761g.f213915a;
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f330013d);
            this.f330014e = snsInfoJ1;
            Object[] objArr = new Object[2];
            objArr[0] = this.f330013d;
            objArr[1] = Boolean.valueOf(snsInfoJ1 == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetSnsObjectDetailListener", "mLoaclId:%s mSnsInfo is null?[%b]", objArr);
            SnsInfo snsInfo = this.f330014e;
            if (snsInfo == null || (timeLine = snsInfo.getTimeLine()) == null) {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
            } else {
                getSnsTimeLineObjectEvent.f51762h.f213993a = timeLine;
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
                z16 = true;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.GetSnsObjectDetailListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTimeLineObjectListener");
        return z16;
    }
}
