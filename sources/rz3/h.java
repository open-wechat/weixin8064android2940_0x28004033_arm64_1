package rz3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveContentView f351186d;

    public h(ImproveContentView improveContentView) {
        this.f351186d = improveContentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TimeLineObject timeLineObjectM1;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$inflateXml$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView$inflateXml$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ImproveContentView.f159215y;
        SnsMethodCalculate.markStartTimeMs("access$singleContentJumpUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ImproveContentView improveContentView = this.f351186d;
        improveContentView.getClass();
        SnsMethodCalculate.markStartTimeMs("singleContentJumpUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        Intent intent = new Intent();
        nz3.p pVar = improveContentView.f159223t;
        intent.putExtra("sns_text_show", (pVar == null || (timeLineObjectM1 = pVar.m1()) == null) ? null : timeLineObjectM1.ContentDesc);
        nz3.p pVar2 = improveContentView.f159223t;
        intent.putExtra("sns_local_id", pVar2 != null ? pVar2.c1() : null);
        intent.putExtra("sns_content_source", 1);
        intent.setClass(improveContentView.getContext(), SnsSingleTextViewUI.class);
        Context context = improveContentView.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView", "singleContentJumpUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView", "singleContentJumpUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("singleContentJumpUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("access$singleContentJumpUI", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveContentView$inflateXml$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$inflateXml$3");
    }
}
