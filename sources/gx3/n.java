package gx3;

import com.tencent.mm.autogen.events.ShareSnsReportEndEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256883d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
    }

    n() {
    }

    public static n valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        n nVar = (n) Enum.valueOf(n.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        return nVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static n[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        n[] nVarArr = (n[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        return nVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        Object obj = this.f256883d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f256883d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                        l lVar = new l();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                        this.f256883d = lVar;
                        obj = lVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                    throw th6;
                }
            }
        }
        l lVar2 = (l) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        return lVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = m.f256879a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.TRUE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        if (Objects.equals(obj, ShareSnsReportEndEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        String strConcat = "provider ".concat(l.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.report.ShareSnsEndListenerProvider");
        return strConcat;
    }
}
