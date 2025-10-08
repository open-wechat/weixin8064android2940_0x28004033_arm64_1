package sy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public enum i0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359609d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
    }

    i0() {
    }

    public static i0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        i0 i0Var = (i0) Enum.valueOf(i0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        return i0Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static i0[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        i0[] i0VarArr = (i0[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        return i0VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        Object obj = this.f359609d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f359609d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                        h0 h0Var = new h0();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                        this.f359609d = h0Var;
                        obj = h0Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                    throw th6;
                }
            }
        }
        h0 h0Var2 = (h0) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        return h0Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        String strConcat = "provider ".concat(h0.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApiProvider");
        return strConcat;
    }
}
