package gx3;

import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256837d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
    }

    a1() {
    }

    public static a1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        a1 a1Var = (a1) Enum.valueOf(a1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        return a1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static a1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        a1[] a1VarArr = (a1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        return a1VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        Object obj = this.f256837d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f256837d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                        z0 z0Var = new z0();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                        this.f256837d = z0Var;
                        obj = z0Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                    throw th6;
                }
            }
        }
        z0 z0Var2 = (z0) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        return z0Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        if (Objects.equals(obj, UpdateForwardMsgIdEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        String strConcat = "provider ".concat(z0.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListenerProvider");
        return strConcat;
    }
}
