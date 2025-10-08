package t90;

import com.tencent.mm.autogen.events.StatusNotifyFunctionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum k6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362521d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
    }

    k6() {
    }

    public static k6 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        k6 k6Var = (k6) Enum.valueOf(k6.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        return k6Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static k6[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        k6[] k6VarArr = (k6[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        return k6VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        Object obj = this.f362521d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f362521d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                        j6 j6Var = new j6();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                        this.f362521d = j6Var;
                        obj = j6Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                    throw th6;
                }
            }
        }
        j6 j6Var2 = (j6) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        return j6Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        if (Objects.equals(obj, StatusNotifyFunctionEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        String strConcat = "provider ".concat(j6.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListenerProvider");
        return strConcat;
    }
}
