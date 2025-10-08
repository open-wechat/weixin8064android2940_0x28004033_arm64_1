package gz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsImproveCoverLayout f257176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SnsImproveCoverLayout snsImproveCoverLayout) {
        super(0);
        this.f257176d = snsImproveCoverLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$foldHeight$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$foldHeight$2");
        Integer numValueOf = Integer.valueOf(is4.a.f(this.f257176d.getContext(), R.dimen.aa_));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$foldHeight$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$foldHeight$2");
        return numValueOf;
    }
}
