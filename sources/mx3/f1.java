package mx3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.oh5;
import wq4.pu5;
import wq4.x4;

/* loaded from: classes4.dex */
public abstract class f1 {
    public static void a(LinkedList linkedList, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("preDownloadAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
        if (linkedList == null) {
            SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
            return;
        }
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            b((x4) linkedList.get(i16), z16);
        }
        SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
    }

    public static void b(x4 x4Var, boolean z16) {
        pu5 pu5Var;
        oh5 oh5Var;
        SnsMethodCalculate.markStartTimeMs("preDownloadAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
        if (x4Var == null || (pu5Var = x4Var.f413981d) == null || (oh5Var = pu5Var.f407657e) == null) {
            SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
            return;
        }
        String strG = yy0.j1.g(oh5Var);
        if (!x8.K0(strG)) {
            ((rd5.t0) rd5.t0.f344539d).g(new a1(x4Var, strG, z16));
        }
        SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
    }

    public static void c(LinkedList linkedList) {
        SnsInfo snsInfoE1;
        SnsMethodCalculate.markStartTimeMs("preDownloadAdLandingPagesForSnsObject", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
        if (linkedList == null) {
            SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesForSnsObject", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
            return;
        }
        a2 a2VarIc = l4.ic();
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            SnsObject snsObject = (SnsObject) linkedList.get(i16);
            if (snsObject != null && (snsInfoE1 = a2VarIc.e1(snsObject.Id)) != null) {
                TimeLineObject timeLine = snsInfoE1.getTimeLine();
                String str = timeLine == null ? "" : timeLine.canvasInfo;
                if (!x8.K0(str)) {
                    ((rd5.t0) rd5.t0.f344539d).g(new b1(str, snsInfoE1.getSnsId()));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesForSnsObject", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
    }
}
