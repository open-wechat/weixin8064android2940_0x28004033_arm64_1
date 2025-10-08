package iv3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f272778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f272779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f272780f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(View view, q1 q1Var, androidx.lifecycle.y yVar) {
        super(0);
        this.f272778d = view;
        this.f272779e = q1Var;
        this.f272780f = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagContainer$2");
        View view = this.f272778d;
        ViewStub viewStub = view != null ? (ViewStub) view.findViewById(R.id.qac) : null;
        ViewGroup viewGroup = viewStub != null ? (ViewGroup) bv3.y0.g(viewStub) : null;
        if (viewGroup == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f272779e.j(), "weird tagContainer inflate!", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagContainer$2");
        return viewGroup;
    }
}
