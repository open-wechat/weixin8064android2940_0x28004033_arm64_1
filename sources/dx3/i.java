package dx3;

import com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import n04.y;

/* loaded from: classes4.dex */
public final class i implements y {
    @Override // n04.y
    public OnlineVideoViewHelper.VideoRptStruct a() {
        SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp$getSnsVideoTask$1");
        OnlineVideoViewHelper.VideoRptStruct videoRptStruct = new OnlineVideoViewHelper.VideoRptStruct();
        SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp$getSnsVideoTask$1");
        return videoRptStruct;
    }

    @Override // n04.y
    public long c() {
        SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp$getSnsVideoTask$1");
        SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp$getSnsVideoTask$1");
        return 0L;
    }
}
