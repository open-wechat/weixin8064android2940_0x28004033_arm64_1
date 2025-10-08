package nw3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;
import com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsImageBackPreview f314905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(SnsImageBackPreview snsImageBackPreview) {
        super(0);
        this.f314905d = snsImageBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$thumbView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$thumbView$2");
        SnsCoverFadeImageView snsCoverFadeImageView = (SnsCoverFadeImageView) this.f314905d.findViewById(R.id.n7m);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$thumbView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$thumbView$2");
        return snsCoverFadeImageView;
    }
}
