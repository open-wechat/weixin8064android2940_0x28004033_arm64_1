package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f159472d;

    /* renamed from: e */
    public final /* synthetic */ int f159473e;

    public m0(o0 o0Var, BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        this.f159472d = baseViewHolder;
        this.f159473e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PhotosContent photosContent;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/PhotoTimeLineItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159472d;
        if (baseViewHolder.isAd && (photosContent = baseViewHolder.T) != null && photosContent.g(0) != null && this.f159473e == 2) {
            m2.j("MiroMsg.PhotoTimeLineItem", "on ad content click", null);
            baseViewHolder.T.g(0).performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/item/PhotoTimeLineItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$3");
    }
}
