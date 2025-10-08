package nw3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;
import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsVideoBackPreview f314914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(SnsVideoBackPreview snsVideoBackPreview) {
        super(0);
        this.f314914d = snsVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$thumbView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$thumbView$2");
        SnsCoverFadeImageView snsCoverFadeImageView = (SnsCoverFadeImageView) this.f314914d.findViewById(R.id.n7t);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$thumbView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$thumbView$2");
        return snsCoverFadeImageView;
    }
}
