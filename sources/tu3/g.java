package tu3;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.i0;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f367043o;

    /* renamed from: p */
    public final /* synthetic */ k f367044p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(BaseTimeLineItem.BaseViewHolder baseViewHolder, k kVar, Activity activity, ViewGroup viewGroup) {
        super("AdCombineGridCardItem", activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, viewGroup);
        this.f367043o = baseViewHolder;
        this.f367044p = kVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        i0 i0Var = snsInfo.getAdXml().adCombinedGridInfo;
        if (i0Var == null) {
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        } else {
            c(new f(this.f367043o, this.f367044p, i0Var));
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        boolean zB = kotlin.jvm.internal.o.b(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        return zB;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void r(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        kotlin.jvm.internal.o.g(model, "model");
        super.r(model);
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(model)) {
            m2.j(j(), "showAdLivingStream onResume", null);
            a aVar = (a) this.f367043o;
            k kVar = this.f367044p;
            kVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getMMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            q84 q84Var = kVar.f367050v;
            SnsMethodCalculate.markEndTimeMs("getMMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            kVar.I(aVar, q84Var);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
        m2.j(j(), "resetComponentState", null);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f367043o;
        ((a) baseViewHolder).f(0);
        ((a) baseViewHolder).e(0);
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4");
    }
}
