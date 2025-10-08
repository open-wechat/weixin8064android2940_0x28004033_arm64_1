package iv3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f273093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(d4 d4Var) {
        super(0);
        this.f273093d = d4Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagBeforeLikeContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagBeforeLikeContainer$2");
        ViewGroup viewGroupV = this.f273093d.V();
        ViewGroup viewGroup = viewGroupV != null ? (ViewGroup) viewGroupV.findViewById(R.id.qwx) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagBeforeLikeContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagBeforeLikeContainer$2");
        return viewGroup;
    }
}
