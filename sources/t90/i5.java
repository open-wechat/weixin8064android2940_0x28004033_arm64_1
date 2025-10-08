package t90;

import com.tencent.mm.autogen.events.ResendSnsEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.r50;

/* loaded from: classes4.dex */
public class i5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f362503d;

    /* renamed from: e */
    public final /* synthetic */ String f362504e;

    public i5(j5 j5Var, ArrayList arrayList, String str) {
        this.f362503d = arrayList;
        this.f362504e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsInfo snsInfoG1;
        TimeLineObject timeLine;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener$1");
        int i16 = com.tencent.mm.plugin.sns.model.e6.f154390a;
        SnsMethodCalculate.markStartTimeMs("checkNeedUpdateSnsContentObjXml", "com.tencent.mm.plugin.sns.model.SnsLogic");
        ArrayList arrayList = this.f362503d;
        if (arrayList == null || arrayList.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("checkNeedUpdateSnsContentObjXml", "com.tencent.mm.plugin.sns.model.SnsLogic");
        } else {
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                int iO = x8.O((String) it.next(), 0);
                if (iO != 0 && (snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(iO)) != null && (timeLine = snsInfoG1.getTimeLine()) != null && (r50Var = timeLine.ContentObj) != null && r50Var.f408747e == 26) {
                    r50Var.f408752m = this.f362504e;
                    com.tencent.mm.plugin.sns.model.l4.ic().Q4(iO, snsInfoG1);
                    ResendSnsEvent resendSnsEvent = new ResendSnsEvent();
                    resendSnsEvent.f52053g.f214494a = iO;
                    resendSnsEvent.e();
                }
            }
            SnsMethodCalculate.markEndTimeMs("checkNeedUpdateSnsContentObjXml", "com.tencent.mm.plugin.sns.model.SnsLogic");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListener$1");
    }
}
