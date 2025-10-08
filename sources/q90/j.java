package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333778d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
    }

    j() {
    }

    public static j valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        j jVar = (j) Enum.valueOf(j.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        return jVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static j[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        j[] jVarArr = (j[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        return jVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        Object obj = this.f333778d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333778d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                        i iVar = new i();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                        this.f333778d = iVar;
                        obj = iVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                    throw th6;
                }
            }
        }
        i iVar2 = (i) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        return iVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        String strConcat = "provider ".concat(i.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.AdDownloadServiceProvider");
        return strConcat;
    }
}
