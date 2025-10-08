package iv3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f273128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(d4 d4Var) {
        super(0);
        this.f273128d = d4Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$cheerNormalIcon$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$cheerNormalIcon$2");
        AdSocialAttitudeView adSocialAttitudeViewI = this.f273128d.I();
        WeImageView weImageView = adSocialAttitudeViewI != null ? (WeImageView) adSocialAttitudeViewI.findViewById(R.id.em6) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$cheerNormalIcon$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$cheerNormalIcon$2");
        return weImageView;
    }
}
