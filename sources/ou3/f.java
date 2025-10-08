package ou3;

import android.util.ArrayMap;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f322521d;

    public f(h hVar) {
        this.f322521d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$mSubmitClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer$mSubmitClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(view, "view");
        h hVar = this.f322521d;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnSubmitBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        SnsMethodCalculate.markStartTimeMs("getAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        mu3.h hVar2 = hVar.f322524b;
        Map mapH = hVar2 != null ? ((mu3.a) hVar2).h("unlike_tag") : null;
        Object obj = mapH != null ? ((ArrayMap) mapH).get("unlike_tag") : null;
        pw3.i iVar = obj instanceof pw3.i ? (pw3.i) obj : null;
        SnsMethodCalculate.markEndTimeMs("getAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        if (iVar != null) {
            view.setTag(iVar);
        }
        boolean zC = hVar.c();
        mu3.i iVar2 = hVar.f322525c;
        if (iVar2 != null) {
            iVar2.b(view, 4, Boolean.valueOf(zC));
        }
        int i16 = uk.b.f373543a;
        m2.j("FeedbackNewStyleDisplayer", "onSubmitBtnClick, isFeedbackConfirm=" + zC, null);
        SnsMethodCalculate.markEndTimeMs("doOnSubmitBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer$mSubmitClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$mSubmitClickListener$1");
    }
}
