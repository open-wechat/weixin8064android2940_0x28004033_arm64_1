package jz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nz3.p f284952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f284953e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f284954f;

    public e2(nz3.p pVar, g2 g2Var, TimeLineObject timeLineObject) {
        this.f284952d = pVar;
        this.f284953e = g2Var;
        this.f284954f = timeLineObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$loadFestivalTail$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure$loadFestivalTail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kx3.c cVar = kx3.c.f294494a;
        nz3.p pVar = this.f284952d;
        cVar.b(pVar.g1(), 1);
        Context context = this.f284953e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kx3.g.D(context, this.f284954f, pVar.isAd());
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure$loadFestivalTail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$loadFestivalTail$1");
    }
}
