package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import eq4.n0;
import pq3.a3;

/* loaded from: classes4.dex */
public final class n implements a3 {

    /* renamed from: a */
    public final /* synthetic */ SuspendableHeroSeekBarView f308027a;

    /* renamed from: b */
    public final /* synthetic */ r f308028b;

    public n(SuspendableHeroSeekBarView suspendableHeroSeekBarView, r rVar) {
        this.f308027a = suspendableHeroSeekBarView;
        this.f308028b = rVar;
    }

    @Override // pq3.a3
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("enableDrag", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$6");
        this.f308027a.setEnableDrag(z16);
        SnsMethodCalculate.markEndTimeMs("enableDrag", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$6");
    }

    @Override // pq3.a3
    public void reset() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$6");
        SuspendableHeroSeekBarView suspendableHeroSeekBarView = this.f308027a;
        kotlinx.coroutines.l.d(suspendableHeroSeekBarView.scope, null, null, new n0(suspendableHeroSeekBarView, null), 3, null);
        m2.j("MicroMsg.HeroSeekBarView", "reset", null);
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$6");
    }

    @Override // pq3.a3
    public void startPlay() {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$6");
        SnsMethodCalculate.markStartTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        w3 w3Var = this.f308028b.f308038f;
        SnsMethodCalculate.markEndTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        this.f308027a.setTotalTimeMs(w3Var != null ? w3Var.getDuration() : 0L);
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$6");
    }
}
