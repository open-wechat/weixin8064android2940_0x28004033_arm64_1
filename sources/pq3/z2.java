package pq3;

import com.tencent.mm.autogen.events.RemoveSnsTaskEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum z2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f330137d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
    }

    z2() {
    }

    public static z2 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        z2 z2Var = (z2) Enum.valueOf(z2.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        return z2Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static z2[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        z2[] z2VarArr = (z2[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        return z2VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        Object obj = this.f330137d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f330137d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                        y2 y2Var = new y2();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                        this.f330137d = y2Var;
                        obj = y2Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                    throw th6;
                }
            }
        }
        y2 y2Var2 = (y2) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        return y2Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        if (Objects.equals(obj, RemoveSnsTaskEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        String strConcat = "provider ".concat(y2.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListenerProvider");
        return strConcat;
    }
}
