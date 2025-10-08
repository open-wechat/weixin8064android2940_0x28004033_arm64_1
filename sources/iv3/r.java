package iv3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q1 q1Var) {
        super(0);
        this.f272978d = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeContinuousBgAlpha$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeContinuousBgAlpha$2");
        AdSocialAttitudeView adSocialAttitudeViewK = this.f272978d.K();
        ViewGroup viewGroup = adSocialAttitudeViewK != null ? (ViewGroup) adSocialAttitudeViewK.findViewById(R.id.q48) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeContinuousBgAlpha$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeContinuousBgAlpha$2");
        return viewGroup;
    }
}
