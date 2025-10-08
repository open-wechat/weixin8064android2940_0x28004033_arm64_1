package t90;

import com.tencent.mm.autogen.events.ChattingUIStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum h6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362502d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
    }

    h6() {
    }

    public static h6 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        h6 h6Var = (h6) Enum.valueOf(h6.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        return h6Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static h6[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        h6[] h6VarArr = (h6[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        return h6VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        Object obj = this.f362502d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f362502d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                        g6 g6Var = new g6();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                        this.f362502d = g6Var;
                        obj = g6Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                    throw th6;
                }
            }
        }
        g6 g6Var2 = (g6) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        return g6Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        if (Objects.equals(obj, ChattingUIStatusEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        String strConcat = "provider ".concat(g6.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.listener.SnsVideoServiceChattingUIStatusListenerProvider");
        return strConcat;
    }
}
