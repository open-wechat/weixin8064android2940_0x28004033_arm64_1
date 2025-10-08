package iv3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q1 q1Var) {
        super(0);
        this.f272915d = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeAnimBackground$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeAnimBackground$2");
        AdSocialAttitudeView adSocialAttitudeViewK = this.f272915d.K();
        FrameLayout frameLayout = adSocialAttitudeViewK != null ? (FrameLayout) adSocialAttitudeViewK.findViewById(R.id.f39779v2) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeAnimBackground$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$attitudeAnimBackground$2");
        return frameLayout;
    }
}
