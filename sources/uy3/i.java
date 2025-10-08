package uy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f376924a;

    /* renamed from: b, reason: collision with root package name */
    public final String f376925b;

    public i(boolean z16, String EduTriggerFeedid) {
        o.g(EduTriggerFeedid, "EduTriggerFeedid");
        this.f376924a = z16;
        this.f376925b = EduTriggerFeedid;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
            return true;
        }
        if (!(obj instanceof i)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
            return false;
        }
        i iVar = (i) obj;
        if (this.f376924a != iVar.f376924a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
            return false;
        }
        boolean zB = o.b(this.f376925b, iVar.f376925b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        int iHashCode = (Boolean.hashCode(this.f376924a) * 31) + this.f376925b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        String str = "SnsMsgStopRemindReportInfo(blockNotifyEduFlag=" + this.f376924a + ", EduTriggerFeedid=" + this.f376925b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        return str;
    }
}
