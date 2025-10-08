package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum a4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333715d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
    }

    a4() {
    }

    public static a4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        a4 a4Var = (a4) Enum.valueOf(a4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        return a4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static a4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        a4[] a4VarArr = (a4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        return a4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        Object obj = this.f333715d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333715d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                        z3 z3Var = new z3();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                        this.f333715d = z3Var;
                        obj = z3Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                    throw th6;
                }
            }
        }
        z3 z3Var2 = (z3) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        return z3Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        String strConcat = "provider ".concat(z3.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewServiceProvider");
        return strConcat;
    }
}
