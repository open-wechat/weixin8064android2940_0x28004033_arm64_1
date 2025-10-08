package iv3;

import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272813d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(q1 q1Var) {
        super(0);
        this.f272813d = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagWordAfterLike$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagWordAfterLike$2");
        ViewGroup viewGroupP = this.f272813d.P();
        AppCompatTextView appCompatTextView = viewGroupP != null ? (AppCompatTextView) viewGroupP.findViewById(R.id.qa7) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagWordAfterLike$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$tagWordAfterLike$2");
        return appCompatTextView;
    }
}
