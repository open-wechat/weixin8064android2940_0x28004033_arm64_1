package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum g4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333760d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
    }

    g4() {
    }

    public static g4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        g4 g4Var = (g4) Enum.valueOf(g4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        return g4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static g4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        g4[] g4VarArr = (g4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        return g4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        Object obj = this.f333760d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333760d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                        f4 f4Var = new f4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                        this.f333760d = f4Var;
                        obj = f4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                    throw th6;
                }
            }
        }
        f4 f4Var2 = (f4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        return f4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        String strConcat = "provider ".concat(f4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureServiceProvider");
        return strConcat;
    }
}
