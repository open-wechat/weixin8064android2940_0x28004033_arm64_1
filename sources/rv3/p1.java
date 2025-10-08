package rv3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p1 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ SnsAdInteractionLabelView f350188a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(SnsAdInteractionLabelView snsAdInteractionLabelView, Looper looper) {
        super(looper);
        this.f350188a = snsAdInteractionLabelView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView$1");
        SnsAdInteractionLabelView snsAdInteractionLabelView = this.f350188a;
        snsAdInteractionLabelView.f153808m++;
        if (snsAdInteractionLabelView.f153805g.getVisibility() == 0) {
            SnsAdInteractionLabelView.a(snsAdInteractionLabelView, snsAdInteractionLabelView.f153805g);
            SnsAdInteractionLabelView.b(snsAdInteractionLabelView, snsAdInteractionLabelView.f153806h);
        } else {
            SnsAdInteractionLabelView.b(snsAdInteractionLabelView, snsAdInteractionLabelView.f153805g);
            SnsAdInteractionLabelView.a(snsAdInteractionLabelView, snsAdInteractionLabelView.f153806h);
        }
        if (!snsAdInteractionLabelView.f153809n) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
            Handler handler = snsAdInteractionLabelView.f153814s;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
            handler.sendEmptyMessageDelayed(1, 2300L);
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView$1");
    }
}
