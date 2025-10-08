package ry3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class h extends com.tencent.mm.plugin.sns.ui.widget.l {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f350709o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f350710p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SnsInfo snsInfo, i iVar, Activity activity, ViewGroup viewGroup) {
        super("AdCombineGridDetailItem", activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, viewGroup);
        this.f350709o = snsInfo;
        this.f350710p = iVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        com.tencent.mm.plugin.sns.storage.i0 i0Var = snsInfo.getAdXml().adCombinedGridInfo;
        if (i0Var == null) {
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        } else {
            c(new g(this.f350710p, i0Var));
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        boolean zB = kotlin.jvm.internal.o.b(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        return zB;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void r(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        kotlin.jvm.internal.o.g(model, "model");
        super.r(model);
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(model)) {
            i iVar = this.f350710p;
            if (i.m(iVar) > 0) {
                SnsMethodCalculate.markStartTimeMs("access$getAdLivingContainerHeight$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                int i16 = iVar.H;
                SnsMethodCalculate.markEndTimeMs("access$getAdLivingContainerHeight$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                if (i16 > 0) {
                    m2.j(j(), "showAdLivingStream onResume", null);
                    View itemRootView = iVar.f350796i;
                    kotlin.jvm.internal.o.f(itemRootView, "itemRootView");
                    SnsMethodCalculate.markStartTimeMs("access$getMMedia", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                    q84 q84VarR = iVar.r();
                    SnsMethodCalculate.markEndTimeMs("access$getMMedia", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                    int iM = i.m(iVar);
                    SnsMethodCalculate.markStartTimeMs("access$getAdLivingContainerHeight$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                    int i17 = iVar.H;
                    SnsMethodCalculate.markEndTimeMs("access$getAdLivingContainerHeight$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                    i.l(iVar, itemRootView, q84VarR, iM, i17);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f350709o)) {
            m2.j(j(), "showAdLivingStream resetComponentState", null);
            i iVar = this.f350710p;
            i.o(iVar, 0);
            i.n(iVar, 0);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2");
    }
}
