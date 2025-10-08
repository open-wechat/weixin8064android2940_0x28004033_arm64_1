package iv3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f273114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d4 f273115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f273116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(View view, d4 d4Var, androidx.lifecycle.y yVar) {
        super(0);
        this.f273114d = view;
        this.f273115e = d4Var;
        this.f273116f = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagContainer$2");
        View view = this.f273114d;
        ViewStub viewStub = view != null ? (ViewStub) view.findViewById(R.id.qwy) : null;
        ViewGroup viewGroup = viewStub != null ? (ViewGroup) bv3.y0.g(viewStub) : null;
        if (viewGroup == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f273115e.j(), "weird tagContainer inflate!", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$tagContainer$2");
        return viewGroup;
    }
}
