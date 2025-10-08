package iv3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f272774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(c6 c6Var) {
        super(0);
        this.f272774d = c6Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerNormalIcon$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerNormalIcon$2");
        AdSocialAttitudeView adSocialAttitudeViewD = c6.D(this.f272774d);
        WeImageView weImageView = adSocialAttitudeViewD != null ? (WeImageView) adSocialAttitudeViewD.findViewById(R.id.r4e) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerNormalIcon$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerNormalIcon$2");
        return weImageView;
    }
}
