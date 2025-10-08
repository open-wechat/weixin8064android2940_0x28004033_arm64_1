package ry3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g implements com.tencent.mm.plugin.sns.ui.widget.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f350707a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.i0 f350708b;

    public g(i iVar, com.tencent.mm.plugin.sns.storage.i0 i0Var) {
        this.f350707a = iVar;
        this.f350708b = i0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public void a(boolean z16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1");
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1");
        i iVar = this.f350707a;
        int i16 = 233;
        i.o(iVar, is4.a.b(iVar.p(), 233));
        i.n(iVar, is4.a.b(iVar.p(), 132));
        com.tencent.mm.plugin.sns.storage.i0 i0Var = this.f350708b;
        if (i0Var.b() == 1) {
            i.o(iVar, is4.a.b(iVar.p(), 248));
            i.n(iVar, is4.a.b(iVar.p(), 140));
            i16 = 248;
        }
        SnsMethodCalculate.markStartTimeMs("getRootContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        ViewGroup viewGroup = iVar.f350718v;
        SnsMethodCalculate.markEndTimeMs("getRootContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        int width = viewGroup != null ? viewGroup.getWidth() : 0;
        if (width != 0 && width < is4.a.b(iVar.p(), i16)) {
            i.o(iVar, width);
            i.n(iVar, (int) ((i.m(iVar) * 132.0f) / 233.0f));
            SnsMethodCalculate.markStartTimeMs("getMViewLogic", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            tu3.a0 a0Var = iVar.f350722z;
            SnsMethodCalculate.markEndTimeMs("getMViewLogic", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            if (a0Var != null) {
                a0Var.k(i0Var, new f(iVar));
            }
        }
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
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1");
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1");
    }
}
