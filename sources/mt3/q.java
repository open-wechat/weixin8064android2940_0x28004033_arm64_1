package mt3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import wq4.r50;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final ADInfo f306789a;

    /* renamed from: b, reason: collision with root package name */
    public final ADXml f306790b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeLineObject f306791c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f306792d;

    /* renamed from: e, reason: collision with root package name */
    public SnsInfo f306793e;

    /* renamed from: f, reason: collision with root package name */
    public int f306794f;

    public q(ADInfo adInfo, ADXml adXml, TimeLineObject timelineObj) {
        kotlin.jvm.internal.o.g(adInfo, "adInfo");
        kotlin.jvm.internal.o.g(adXml, "adXml");
        kotlin.jvm.internal.o.g(timelineObj, "timelineObj");
        this.f306789a = adInfo;
        this.f306790b = adXml;
        this.f306791c = timelineObj;
        r50 r50Var = timelineObj.ContentObj;
        boolean z16 = true;
        if (!(r50Var != null && r50Var.f408747e == 5)) {
            if (!(r50Var != null && r50Var.f408747e == 15)) {
                z16 = false;
            }
        }
        this.f306792d = z16;
    }

    public static final q a(SnsInfo snsInfo) {
        q qVar;
        ADXml adXml;
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
        SnsMethodCalculate.markStartTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.model.AdDataModel$Companion");
        ADInfo adInfo = snsInfo != null ? snsInfo.getAdInfo() : null;
        if (adInfo == null || snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (timeLine = snsInfo.getTimeLine()) == null) {
            SnsMethodCalculate.markEndTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.model.AdDataModel$Companion");
            qVar = null;
            SnsMethodCalculate.markEndTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
            return qVar;
        }
        qVar = new q(adInfo, adXml, timeLine);
        SnsMethodCalculate.markEndTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.model.AdDataModel$Companion");
        SnsMethodCalculate.markEndTimeMs("getAdDataModel", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
        return qVar;
    }
}
