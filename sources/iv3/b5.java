package iv3;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f272721d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(c6 c6Var) {
        super(0);
        this.f272721d = c6Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerContainer$2");
        AdSocialAttitudeView adSocialAttitudeViewD = c6.D(this.f272721d);
        LinearLayout linearLayout = adSocialAttitudeViewD != null ? (LinearLayout) adSocialAttitudeViewD.findViewById(R.id.btv) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCheerContainer$2");
        return linearLayout;
    }
}
