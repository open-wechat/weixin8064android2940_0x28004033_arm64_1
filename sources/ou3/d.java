package ou3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f322519d;

    public d(h hVar) {
        this.f322519d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$mComplaintLayoutClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer$mComplaintLayoutClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(view, "view");
        h hVar = this.f322519d;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnComplaintClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        mu3.i iVar = hVar.f322525c;
        if (iVar != null) {
            iVar.b(view, 3, null);
        }
        int i16 = uk.b.f373543a;
        m2.j("FeedbackNewStyleDisplayer", "onComplaintClick", null);
        SnsMethodCalculate.markEndTimeMs("doOnComplaintClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer$mComplaintLayoutClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$mComplaintLayoutClickListener$1");
    }
}
