package com.tencent.mm.plugin.sns.ui.item;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class i implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f159436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem f159437e;

    public i(BaseTimeLineItem baseTimeLineItem, View view) {
        this.f159437e = baseTimeLineItem;
        this.f159436d = view;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$9");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int[] iArr = new int[2];
        if (view.getTag(R.id.ohu) instanceof int[]) {
            iArr = (int[]) view.getTag(R.id.ohu);
        }
        BaseTimeLineItem baseTimeLineItem = this.f159437e;
        o55.r rVarK = baseTimeLineItem.f159344h.k();
        View view2 = this.f159436d;
        com.tencent.mm.plugin.sns.ui.listener.i iVar = baseTimeLineItem.f159344h.f160248f;
        rVarK.h(view2, iVar.f159816x, iVar.f159803k, iArr[0], iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$9");
        return true;
    }
}
