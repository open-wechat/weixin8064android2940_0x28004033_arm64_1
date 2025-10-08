package oz3;

import com.tencent.mm.autogen.events.SnsSessionChangeEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f323541d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
    }

    y() {
    }

    public static y valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        y yVar = (y) Enum.valueOf(y.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        return yVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static y[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        y[] yVarArr = (y[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        return yVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        Object obj = this.f323541d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f323541d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                        w wVar = new w();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                        this.f323541d = wVar;
                        obj = wVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                    throw th6;
                }
            }
        }
        w wVar2 = (w) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        return wVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = x.f323538a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.TRUE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        if (Objects.equals(obj, SnsSessionChangeEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        String strConcat = "provider ".concat(w.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListenerProvider");
        return strConcat;
    }
}
