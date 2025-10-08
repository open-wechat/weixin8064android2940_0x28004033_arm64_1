package jz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f285080d;

    public p0(r0 r0Var) {
        this.f285080d = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/FoldImproveTimelineItem$loadCustomItemInfo$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_ws_use_page_v3_for_old, false);
        ix3.b bVar = ix3.b.f274979a;
        r0 r0Var = this.f285080d;
        Context context = r0Var.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pz3.a data = r0Var.getData();
        bVar.a(context, data != null ? data.k() : null, zNa, true);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/FoldImproveTimelineItem$loadCustomItemInfo$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2$1");
    }
}
