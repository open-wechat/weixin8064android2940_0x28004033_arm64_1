package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y7 implements e8 {
    public y7(x7 x7Var) {
    }

    @Override // com.tencent.mm.plugin.sns.model.e8
    public void onPostEnd(final int i16, final boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.model.UploadManager$1");
        zq.g.b(f8.class, new zq.o() { // from class: com.tencent.mm.plugin.sns.model.y7$$b
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                SnsMethodCalculate.markStartTimeMs("lambda$onPostEnd$0", "com.tencent.mm.plugin.sns.model.UploadManager$1");
                s90.f0 f0Var = (s90.f0) ((f8) nVar);
                f0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("onPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                SnsMethodCalculate.markStartTimeMs("reportTagSearchOnSnsPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                boolean z17 = z16;
                int i17 = i16;
                if (z17) {
                    ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
                    if (i17 <= 0) {
                        SnsMethodCalculate.markEndTimeMs("reportTagSearchOnSnsPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                    } else {
                        ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).da(2, "SnsPostEnd_" + i17, jx3.s.class, new s90.e0(f0Var, i17));
                        SnsMethodCalculate.markEndTimeMs("reportTagSearchOnSnsPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("reportTagSearchOnSnsPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                }
                SnsMethodCalculate.markStartTimeMs("reportTextSubmitOnPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                gx3.u0 u0VarA = gx3.u0.f256913j.a();
                if (u0VarA != null) {
                    SnsInfo snsInfoG1 = l4.ic().G1(i17);
                    if (snsInfoG1 != null) {
                        long j16 = snsInfoG1.field_snsId;
                        if (j16 != 0) {
                            String strT0 = pw3.x0.t0(j16);
                            SnsMethodCalculate.markStartTimeMs("setPublishFeedId", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
                            kotlin.jvm.internal.o.g(strT0, "<set-?>");
                            u0VarA.f256916b = strT0;
                            SnsMethodCalculate.markEndTimeMs("setPublishFeedId", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
                        }
                    }
                    SnsMethodCalculate.markStartTimeMs("setOpResult", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
                    u0VarA.f256923i = 1;
                    SnsMethodCalculate.markEndTimeMs("setOpResult", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
                    u0VarA.b();
                }
                SnsMethodCalculate.markEndTimeMs("reportTextSubmitOnPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                SnsMethodCalculate.markEndTimeMs("onPostEnd", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                SnsMethodCalculate.markEndTimeMs("lambda$onPostEnd$0", "com.tencent.mm.plugin.sns.model.UploadManager$1");
                return false;
            }
        });
        SnsMethodCalculate.markEndTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.model.UploadManager$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.e8
    public void updateBackView(final com.tencent.mm.plugin.sns.storage.s1 s1Var) {
        SnsMethodCalculate.markStartTimeMs("updateBackView", "com.tencent.mm.plugin.sns.model.UploadManager$1");
        zq.g.b(f8.class, new zq.o(s1Var) { // from class: com.tencent.mm.plugin.sns.model.y7$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                SnsMethodCalculate.markStartTimeMs("lambda$updateBackView$1", "com.tencent.mm.plugin.sns.model.UploadManager$1");
                ((s90.f0) ((f8) nVar)).getClass();
                SnsMethodCalculate.markStartTimeMs("updateBackView", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                SnsMethodCalculate.markEndTimeMs("updateBackView", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener");
                SnsMethodCalculate.markEndTimeMs("lambda$updateBackView$1", "com.tencent.mm.plugin.sns.model.UploadManager$1");
                return false;
            }
        });
        SnsMethodCalculate.markEndTimeMs("updateBackView", "com.tencent.mm.plugin.sns.model.UploadManager$1");
    }
}
