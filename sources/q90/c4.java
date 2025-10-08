package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum c4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333730d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
    }

    c4() {
    }

    public static c4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        c4 c4Var = (c4) Enum.valueOf(c4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        return c4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static c4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        c4[] c4VarArr = (c4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        return c4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        Object obj = this.f333730d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333730d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                        b4 b4Var = new b4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                        this.f333730d = b4Var;
                        obj = b4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                    throw th6;
                }
            }
        }
        b4 b4Var2 = (b4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        return b4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        String strConcat = "provider ".concat(b4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.LiteAppAdWebViewServiceProvider");
        return strConcat;
    }
}
