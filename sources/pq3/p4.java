package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum p4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f330041d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
    }

    p4() {
    }

    public static p4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        p4 p4Var = (p4) Enum.valueOf(p4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        return p4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static p4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        p4[] p4VarArr = (p4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        return p4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        Object obj = this.f330041d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f330041d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                        o4 o4Var = new o4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                        this.f330041d = o4Var;
                        obj = o4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                    throw th6;
                }
            }
        }
        o4 o4Var2 = (o4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        return o4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        String strConcat = "provider ".concat(o4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.SnsStatServiceProvider");
        return strConcat;
    }
}
