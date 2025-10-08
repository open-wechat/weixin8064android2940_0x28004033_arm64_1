package iv3;

import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f272809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(c6 c6Var) {
        super(0);
        this.f272809d = c6Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCommentTv$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCommentTv$2");
        AdSocialAttitudeView adSocialAttitudeViewD = c6.D(this.f272809d);
        AppCompatTextView appCompatTextView = adSocialAttitudeViewD != null ? (AppCompatTextView) adSocialAttitudeViewD.findViewById(R.id.c86) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCommentTv$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mCommentTv$2");
        return appCompatTextView;
    }
}
