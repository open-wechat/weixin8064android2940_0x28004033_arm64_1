package mu3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ d f307128d;

    public b(d dVar) {
        this.f307128d = dVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer$1");
        if (view.getVisibility() == 0) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            d dVar = this.f307128d;
            TextView textView = dVar.f307146w;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            if (textView != null) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                int i36 = dVar.C;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                TextView textView2 = dVar.f307146w;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                if (i36 != textView2.getWidth()) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                    dVar.a(0);
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer$1");
    }
}
