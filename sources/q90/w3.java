package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum w3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333855d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
    }

    w3() {
    }

    public static w3 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        w3 w3Var = (w3) Enum.valueOf(w3.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        return w3Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static w3[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        w3[] w3VarArr = (w3[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        return w3VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        Object obj = this.f333855d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333855d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                        v3 v3Var = new v3();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                        this.f333855d = v3Var;
                        obj = v3Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                    throw th6;
                }
            }
        }
        v3 v3Var2 = (v3) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        return v3Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        String strConcat = "provider ".concat(v3.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.FinderTopicRequestServiceProvider");
        return strConcat;
    }
}
