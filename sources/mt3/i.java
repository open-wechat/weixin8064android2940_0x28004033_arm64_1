package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class i extends z {

    /* renamed from: d, reason: collision with root package name */
    public static final i f306687d = new i();

    /* renamed from: e, reason: collision with root package name */
    public static final String f306688e = "AdComplianceModelManager";

    /* renamed from: f, reason: collision with root package name */
    public static final c f306689f = c.f306652a;

    @Override // mt3.z
    public void b() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager");
        SnsMethodCalculate.markStartTimeMs("getModelFlows", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        Map map = this.f306882a;
        SnsMethodCalculate.markEndTimeMs("getModelFlows", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        ((LinkedHashMap) map).clear();
        SnsMethodCalculate.markStartTimeMs("getMutexes", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        Map map2 = this.f306883b;
        SnsMethodCalculate.markEndTimeMs("getMutexes", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        ((LinkedHashMap) map2).clear();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager");
    }

    @Override // mt3.z
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager");
        return f306688e;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019c A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:14:0x004d, B:70:0x0194, B:72:0x019c), top: B:83:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(com.tencent.mm.plugin.sns.storage.SnsInfo r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mt3.i.g(com.tencent.mm.plugin.sns.storage.SnsInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final c h() {
        SnsMethodCalculate.markStartTimeMs("getDownloadInfoMap", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager");
        SnsMethodCalculate.markEndTimeMs("getDownloadInfoMap", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager");
        return f306689f;
    }
}
