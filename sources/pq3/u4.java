package pq3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.storage.w6;
import wq4.q84;

@cv4.b
/* loaded from: classes4.dex */
public class u4 extends bv4.w implements cw3.o0 {
    public boolean aa(long j16) {
        SnsMethodCalculate.markStartTimeMs("hasMedia", "com.tencent.mm.plugin.sns.TimeLineHelperService");
        SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(j16);
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("hasMedia", "com.tencent.mm.plugin.sns.TimeLineHelperService");
            return false;
        }
        if (snsInfoE1.getTimeLine().ContentObj.f408750h.size() > 0) {
            SnsMethodCalculate.markEndTimeMs("hasMedia", "com.tencent.mm.plugin.sns.TimeLineHelperService");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasMedia", "com.tencent.mm.plugin.sns.TimeLineHelperService");
        return false;
    }

    public TimeLineObject da(String str) {
        SnsMethodCalculate.markStartTimeMs("parserFromXml", "com.tencent.mm.plugin.sns.TimeLineHelperService");
        TimeLineObject timeLineObjectP = tv0.y.p(str);
        SnsMethodCalculate.markEndTimeMs("parserFromXml", "com.tencent.mm.plugin.sns.TimeLineHelperService");
        return timeLineObjectP;
    }

    public void fa(long j16, ImageView imageView, int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.TimeLineHelperService");
        SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(j16);
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.TimeLineHelperService");
            return;
        }
        TimeLineObject timeLine = snsInfoE1.getTimeLine();
        if (timeLine.ContentObj.f408750h.size() > 0) {
            q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(0);
            Bitmap bitmapS = com.tencent.mm.plugin.sns.model.l4.Na().s(q84Var);
            if (bitmapS != null) {
                imageView.setImageBitmap(bitmapS);
            } else {
                com.tencent.mm.plugin.sns.model.l4.Na().b0(snsInfoE1.getSnsId(), q84Var, imageView, i16, w6.f183865k);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.TimeLineHelperService");
    }
}
