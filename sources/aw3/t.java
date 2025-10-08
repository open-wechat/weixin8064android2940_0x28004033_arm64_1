package aw3;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class t implements sr3.a {

    /* renamed from: a */
    public final /* synthetic */ TwistCoverView f10184a;

    public t(TwistCoverView twistCoverView) {
        this.f10184a = twistCoverView;
    }

    public void a(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onDegreeChange", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$3");
        TwistCoverView twistCoverView = this.f10184a;
        int i16 = TwistCoverView.C;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        com.tencent.mm.plugin.sns.storage.r rVar = twistCoverView.f154133i;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (rVar == null) {
            m2.s("TwistCoverView", "onDegreeChange, twistInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("onDegreeChange", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$3");
            return;
        }
        boolean z16 = rVar.f156376i;
        if (z16 && f17 > 0.0f) {
            f17 = 0.0f;
        }
        float f18 = (z16 || f17 >= 0.0f) ? f17 : 0.0f;
        float fAbs = Math.abs(f18 / rVar.f156375h);
        float fAbs2 = Math.abs(f18);
        TwistCoverView twistCoverView2 = this.f10184a;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        float f19 = twistCoverView2.f154147z;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        if (fAbs2 > f19) {
            TwistCoverView twistCoverView3 = this.f10184a;
            float fAbs3 = Math.abs(f18);
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            twistCoverView3.f154147z = fAbs3;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        }
        TwistCoverView twistCoverView4 = this.f10184a;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        Handler handler = twistCoverView4.f154146y;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
        Message messageObtain = Message.obtain(handler, 2);
        messageObtain.arg1 = (int) (fAbs * 1000.0f);
        messageObtain.sendToTarget();
        SnsMethodCalculate.markEndTimeMs("onDegreeChange", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$3");
    }
}
