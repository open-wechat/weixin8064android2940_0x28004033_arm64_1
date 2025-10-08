package iv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ au3.n f272756e;

    public d0(q1 q1Var, au3.n nVar) {
        this.f272755d = q1Var;
        this.f272756e = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$bindTagInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = (m) ((kotlinx.coroutines.flow.g3) q1.y(this.f272755d)).getValue();
        if (mVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$bindTagInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$3");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("isLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
        SnsMethodCalculate.markEndTimeMs("isLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
        if (mVar.f272874a && !mVar.b() && !mVar.a()) {
            this.f272756e.k(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$bindTagInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$3");
    }
}
