package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum a5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333718d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
    }

    a5() {
    }

    public static a5 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        a5 a5Var = (a5) Enum.valueOf(a5.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        return a5Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static a5[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        a5[] a5VarArr = (a5[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        return a5VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        Object obj = this.f333718d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333718d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                        z4 z4Var = new z4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                        this.f333718d = z4Var;
                        obj = z4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                    throw th6;
                }
            }
        }
        z4 z4Var2 = (z4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        return z4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        String strConcat = "provider ".concat(z4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.SnsShareObjectServiceProvider");
        return strConcat;
    }
}
