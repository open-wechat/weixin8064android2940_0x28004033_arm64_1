package nw3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverNoFadeImageView;
import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsVideoBackPreview f314910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(SnsVideoBackPreview snsVideoBackPreview) {
        super(0);
        this.f314910d = snsVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$foldThumbView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$foldThumbView$2");
        SnsCoverNoFadeImageView snsCoverNoFadeImageView = (SnsCoverNoFadeImageView) this.f314910d.findViewById(R.id.oyc);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$foldThumbView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$foldThumbView$2");
        return snsCoverNoFadeImageView;
    }
}
