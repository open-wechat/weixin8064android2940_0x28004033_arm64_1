package pq3;

import com.tencent.mm.autogen.events.UpdateSnsTagListEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum e5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f329930d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
    }

    e5() {
    }

    public static e5 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        e5 e5Var = (e5) Enum.valueOf(e5.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        return e5Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static e5[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        e5[] e5VarArr = (e5[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        return e5VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        Object obj = this.f329930d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f329930d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                        d5 d5Var = new d5();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                        this.f329930d = d5Var;
                        obj = d5Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                    throw th6;
                }
            }
        }
        d5 d5Var2 = (d5) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        return d5Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        if (Objects.equals(obj, UpdateSnsTagListEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        String strConcat = "provider ".concat(d5.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.UpdateSnsTagListListenerProvider");
        return strConcat;
    }
}
