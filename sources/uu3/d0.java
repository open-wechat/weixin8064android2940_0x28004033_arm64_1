package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsInfo f375720d;

    /* renamed from: e */
    public final /* synthetic */ o0 f375721e;

    /* renamed from: f */
    public final /* synthetic */ au3.n f375722f;

    public d0(SnsInfo snsInfo, o0 o0Var, au3.n nVar) {
        this.f375720d = snsInfo;
        this.f375721e = o0Var;
        this.f375722f = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nr3.i4 i4Var = nr3.i4.f313689a;
        kotlin.jvm.internal.o.d(view);
        SnsInfo snsInfo = this.f375720d;
        String localid = snsInfo.getLocalid();
        TimeLineObject timeLine = snsInfo.getTimeLine();
        o0 o0Var = this.f375721e;
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        i4Var.a(view, localid, timeLine, o0Var.f375947r, o0Var.G(), o0Var.F(), this.f375722f, false);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$4");
    }
}
