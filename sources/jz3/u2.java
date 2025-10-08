package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.MusicView;

/* loaded from: classes4.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f285129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(a3 a3Var) {
        super(0);
        this.f285129d = a3Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicMvRoot$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicMvRoot$2");
        MusicView musicViewQ = a3.Q(this.f285129d);
        View musicContainer = musicViewQ != null ? musicViewQ.getMusicContainer() : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicMvRoot$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicMvRoot$2");
        return musicContainer;
    }
}
