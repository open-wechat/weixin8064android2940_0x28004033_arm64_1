package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.w3;

/* loaded from: classes4.dex */
public final class o implements eq4.h0 {

    /* renamed from: a */
    public final /* synthetic */ r f308029a;

    public o(r rVar) {
        this.f308029a = rVar;
    }

    @Override // eq4.h0
    public long a() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPlayTimeMs", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$7");
        SnsMethodCalculate.markStartTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        w3 w3Var = this.f308029a.f308038f;
        SnsMethodCalculate.markEndTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        kotlin.jvm.internal.o.d(w3Var);
        long currentPosition = w3Var.getCurrentPosition();
        SnsMethodCalculate.markEndTimeMs("getCurrentPlayTimeMs", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$7");
        return currentPosition;
    }
}
