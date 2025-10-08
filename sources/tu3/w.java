package tu3;

import android.view.View;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import nr3.i4;

/* loaded from: classes4.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f367079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f367080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f367081f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f367082g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ au3.n f367083h;

    public w(SnsInfo snsInfo, String str, TimeLineObject timeLineObject, a0 a0Var, au3.n nVar) {
        this.f367079d = snsInfo;
        this.f367080e = str;
        this.f367081f = timeLineObject;
        this.f367082g = a0Var;
        this.f367083h = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$updateGridUIModel$7$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/combinegrid/AdCombineGridCardViewLogic$updateGridUIModel$7$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.d(this.f367079d);
        i4 i4Var = i4.f313689a;
        kotlin.jvm.internal.o.d(view);
        String str = this.f367080e;
        TimeLineObject timeLineObject = this.f367081f;
        a0 a0Var = this.f367082g;
        a0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        SnsMethodCalculate.markEndTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        k4 k4Var = a0Var.f367027h;
        SnsMethodCalculate.markStartTimeMs("getMSource", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        SnsMethodCalculate.markEndTimeMs("getMSource", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        int i16 = a0Var.f367024e;
        SnsMethodCalculate.markStartTimeMs("getMSnsAdstatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        SnsMethodCalculate.markEndTimeMs("getMSnsAdstatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        i4Var.a(view, str, timeLineObject, k4Var, i16, a0Var.f367023d, this.f367083h, false);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/combinegrid/AdCombineGridCardViewLogic$updateGridUIModel$7$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$updateGridUIModel$7$4");
    }
}
