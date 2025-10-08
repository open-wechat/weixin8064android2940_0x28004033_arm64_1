package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class n7 extends o7 {
    public final String K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(MMActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.K = "MicroMsg.SnsUpload.PicV2Widget";
    }

    @Override // com.tencent.mm.plugin.sns.ui.o7
    public View s(View view, View view2, DynamicGridView dynamicGridView, View view3, View view4) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.PicV2Widget");
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f160087h == null);
        com.tencent.mm.sdk.platformtools.m2.j(this.K, "initView: previewImage null[%b]", objArr);
        u4 u4Var = this.f160087h;
        w7 w7Var = this.f160086g;
        if (u4Var == null) {
            MMActivity mMActivity = this.f159994d;
            ArrayList arrayListD = w7Var.d();
            kotlin.jvm.internal.o.f(arrayListD, "getMedias(...)");
            SnsMethodCalculate.markStartTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListD.iterator();
            while (it.hasNext()) {
                arrayList.add(new SnsPublishImageItem((String) it.next(), 0, 0, 0, 8, null));
            }
            SnsMethodCalculate.markEndTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            this.f160087h = new k04.j(view, view2, view3, view4, mMActivity, arrayList, this.f160104y, dynamicGridView, this.H, this.I, !this.f160097r);
        } else {
            ArrayList arrayListD2 = w7Var.d();
            kotlin.jvm.internal.o.f(arrayListD2, "getMedias(...)");
            SnsMethodCalculate.markStartTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayListD2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(new SnsPublishImageItem((String) it5.next(), 0, 0, 0, 8, null));
            }
            SnsMethodCalculate.markEndTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            ((k04.s) u4Var).g(new ArrayList(arrayList2), this.f160104y);
            u4 u4Var2 = this.f160087h;
            kotlin.jvm.internal.o.e(u4Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgV2View");
            ((k04.j) u4Var2).f(w7Var.c());
        }
        k04.s sVar = (k04.s) this.f160087h;
        sVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
        DynamicGridView dynamicGridView2 = sVar.f285487c;
        kotlin.jvm.internal.o.f(dynamicGridView2, "getView(...)");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.PicV2Widget");
        return dynamicGridView2;
    }
}
