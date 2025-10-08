package iv3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(q1 q1Var) {
        super(0);
        this.f272836d = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$continuousIcon$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$continuousIcon$2");
        AdSocialAttitudeView adSocialAttitudeViewK = this.f272836d.K();
        WeImageView weImageView = adSocialAttitudeViewK != null ? (WeImageView) adSocialAttitudeViewK.findViewById(R.id.q46) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$continuousIcon$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$continuousIcon$2");
        return weImageView;
    }
}
