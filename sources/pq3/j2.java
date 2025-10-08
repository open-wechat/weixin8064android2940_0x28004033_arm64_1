package pq3;

import com.tencent.mm.autogen.events.GetSnsObjectDetailEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum j2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f329978d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
    }

    j2() {
    }

    public static j2 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        j2 j2Var = (j2) Enum.valueOf(j2.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        return j2Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static j2[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        j2[] j2VarArr = (j2[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        return j2VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        Object obj = this.f329978d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f329978d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                        i2 i2Var = new i2();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                        this.f329978d = i2Var;
                        obj = i2Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                    throw th6;
                }
            }
        }
        i2 i2Var2 = (i2) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        return i2Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        if (Objects.equals(obj, GetSnsObjectDetailEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        String strConcat = "provider ".concat(i2.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListenerProvider");
        return strConcat;
    }
}
