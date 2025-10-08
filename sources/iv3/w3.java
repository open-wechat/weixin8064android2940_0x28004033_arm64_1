package iv3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f273074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(d4 d4Var) {
        super(0);
        this.f273074d = d4Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagAfterLikeContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagAfterLikeContainer$2");
        ViewGroup viewGroupV = this.f273074d.V();
        ViewGroup viewGroup = viewGroupV != null ? (ViewGroup) viewGroupV.findViewById(R.id.qww) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagAfterLikeContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagAfterLikeContainer$2");
        return viewGroup;
    }
}
