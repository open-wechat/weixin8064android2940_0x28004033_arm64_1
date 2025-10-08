package sy3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFakeVideoPlayUIC f359589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(SnsFakeVideoPlayUIC snsFakeVideoPlayUIC) {
        super(0);
        this.f359589d = snsFakeVideoPlayUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$backgroundVideoPreview$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$backgroundVideoPreview$2");
        VideoCompositionPlayView videoCompositionPlayView = (VideoCompositionPlayView) this.f359589d.findViewById(R.id.oxx);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$backgroundVideoPreview$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$backgroundVideoPreview$2");
        return videoCompositionPlayView;
    }
}
