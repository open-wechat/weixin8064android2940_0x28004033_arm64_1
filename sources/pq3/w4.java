package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum w4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f330110d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
    }

    w4() {
    }

    public static w4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        w4 w4Var = (w4) Enum.valueOf(w4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        return w4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static w4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        w4[] w4VarArr = (w4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        return w4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        Object obj = this.f330110d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f330110d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                        u4 u4Var = new u4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                        this.f330110d = u4Var;
                        obj = u4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                    throw th6;
                }
            }
        }
        u4 u4Var2 = (u4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        return u4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                return list;
            case "onProcess":
                List list2 = v4.f330099a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        String strConcat = "provider ".concat(u4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.TimeLineHelperServiceProvider");
        return strConcat;
    }
}
