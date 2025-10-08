package pq3;

import com.tencent.mm.autogen.events.RecentlySnsMediaObjEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum x2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f330113d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
    }

    x2() {
    }

    public static x2 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        x2 x2Var = (x2) Enum.valueOf(x2.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        return x2Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static x2[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        x2[] x2VarArr = (x2[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        return x2VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        Object obj = this.f330113d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f330113d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                        w2 w2Var = new w2();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                        this.f330113d = w2Var;
                        obj = w2Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                    throw th6;
                }
            }
        }
        w2 w2Var2 = (w2) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        return w2Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        if (Objects.equals(obj, RecentlySnsMediaObjEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        String strConcat = "provider ".concat(w2.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.RecentlySnsMediaObjListenerProvider");
        return strConcat;
    }
}
