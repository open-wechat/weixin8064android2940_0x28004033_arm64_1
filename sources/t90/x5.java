package t90;

import com.tencent.mm.autogen.events.SnsLuckyMoneyIDKeyReportEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum x5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362619d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
    }

    x5() {
    }

    public static x5 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        x5 x5Var = (x5) Enum.valueOf(x5.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        return x5Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static x5[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        x5[] x5VarArr = (x5[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        return x5VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        Object obj = this.f362619d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f362619d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                        w5 w5Var = new w5();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                        this.f362619d = w5Var;
                        obj = w5Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                    throw th6;
                }
            }
        }
        w5 w5Var2 = (w5) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        return w5Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        if (Objects.equals(obj, SnsLuckyMoneyIDKeyReportEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        String strConcat = "provider ".concat(w5.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListenerProvider");
        return strConcat;
    }
}
