package t90;

import com.tencent.mm.autogen.events.ResendSnsByUpdateXmlEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum k5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362518d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
    }

    k5() {
    }

    public static k5 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        k5 k5Var = (k5) Enum.valueOf(k5.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        return k5Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static k5[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        k5[] k5VarArr = (k5[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        return k5VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        Object obj = this.f362518d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f362518d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                        j5 j5Var = new j5();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                        this.f362518d = j5Var;
                        obj = j5Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                    throw th6;
                }
            }
        }
        j5 j5Var2 = (j5) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        return j5Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        if (Objects.equals(obj, ResendSnsByUpdateXmlEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        String strConcat = "provider ".concat(j5.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.listener.ResendSnsByUpdateXmlListenerProvider");
        return strConcat;
    }
}
