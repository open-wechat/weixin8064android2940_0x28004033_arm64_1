package oz3;

import com.tencent.mm.autogen.events.GetSnsTimelineReportParamsEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f323519d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
    }

    q() {
    }

    public static q valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        q qVar = (q) Enum.valueOf(q.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        return qVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static q[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        q[] qVarArr = (q[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        return qVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        Object obj = this.f323519d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f323519d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                        o oVar = new o();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                        this.f323519d = oVar;
                        obj = oVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                    throw th6;
                }
            }
        }
        o oVar2 = (o) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        return oVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = p.f323516a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.TRUE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        if (Objects.equals(obj, GetSnsTimelineReportParamsEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        String strConcat = "provider ".concat(o.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.report.GetSnsReportParamsListenerProvider");
        return strConcat;
    }
}
