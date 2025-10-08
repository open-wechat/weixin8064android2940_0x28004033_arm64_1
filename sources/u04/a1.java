package u04;

import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.u4;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a1 implements k04.d {

    /* renamed from: a */
    public final /* synthetic */ c1 f368805a;

    public a1(c1 c1Var) {
        this.f368805a = c1Var;
    }

    @Override // k04.d
    public void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc$itemChangePositionCallback$1");
        c1 c1Var = this.f368805a;
        c1Var.f("moveItem: fromPos: " + i16 + " toPos: " + i17);
        z0 z0VarM = c1Var.m();
        z0VarM.getClass();
        SnsMethodCalculate.markStartTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        v04.b bVar = z0VarM.f368903n;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        if (i16 != i17 && bVar.f377730a.size() > i16) {
            SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem = (SnsPublishBaseMultiPicItem) bVar.f377730a.remove(i16);
            ArrayList arrayList = (ArrayList) bVar.f377731b;
            arrayList.remove(i16);
            if (i17 < bVar.f377730a.size()) {
                bVar.f377730a.add(i17, snsPublishBaseMultiPicItem);
                String strB = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB);
                arrayList.add(i17, strB);
            } else {
                bVar.f377730a.add(snsPublishBaseMultiPicItem);
                String strB2 = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB2);
                arrayList.add(strB2);
            }
            SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        } else {
            SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        }
        SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc$itemChangePositionCallback$1");
    }

    @Override // k04.d
    public void removeItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc$itemChangePositionCallback$1");
        c1 c1Var = this.f368805a;
        c1Var.f("removeItem: pos: " + i16);
        SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        MMActivity mMActivityC = c1Var.c();
        SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        z0 z0VarM = c1Var.m();
        z0VarM.getClass();
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        z0VarM.w((SnsPublishBaseMultiPicItem) z0VarM.f368903n.e().get(i16), true);
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        if (mMActivityC instanceof SnsUploadUI) {
            ((SnsUploadUI) mMActivityC).i7();
        }
        SnsMethodCalculate.markStartTimeMs("access$getPreviewImage$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        u4 u4Var = c1Var.f368812n;
        SnsMethodCalculate.markEndTimeMs("access$getPreviewImage$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
        kotlin.jvm.internal.o.e(u4Var, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        ((k04.s) u4Var).f(c1Var.m().v().f());
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc$itemChangePositionCallback$1");
    }
}
