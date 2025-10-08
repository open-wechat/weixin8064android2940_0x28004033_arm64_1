package ou3;

import android.view.WindowManager;
import com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FeedbackItemContainer f322518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FeedbackItemContainer feedbackItemContainer) {
        super(0);
        this.f322518d = feedbackItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer$mScreenWidth$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer$mScreenWidth$2");
        Object systemService = this.f322518d.getContext().getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        Integer numValueOf = Integer.valueOf(Math.min(windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight()));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer$mScreenWidth$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer$mScreenWidth$2");
        return numValueOf;
    }
}
