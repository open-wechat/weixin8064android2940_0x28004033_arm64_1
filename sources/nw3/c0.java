package nw3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;
import com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsWeComImageBackPreview f314877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(SnsWeComImageBackPreview snsWeComImageBackPreview) {
        super(0);
        this.f314877d = snsWeComImageBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$thumbView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$thumbView$2");
        SnsCoverFadeImageView snsCoverFadeImageView = (SnsCoverFadeImageView) this.f314877d.findViewById(R.id.n7m);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$thumbView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$thumbView$2");
        return snsCoverFadeImageView;
    }
}
