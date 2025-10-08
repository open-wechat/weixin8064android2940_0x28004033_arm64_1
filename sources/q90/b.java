package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum b implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333721d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
    }

    b() {
    }

    public static b valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        b bVar = (b) Enum.valueOf(b.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        return bVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static b[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        b[] bVarArr = (b[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        return bVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        Object obj = this.f333721d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333721d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                        a aVar = new a();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                        this.f333721d = aVar;
                        obj = aVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                    throw th6;
                }
            }
        }
        a aVar2 = (a) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        return aVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        String strConcat = "provider ".concat(a.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadServiceProvider");
        return strConcat;
    }
}
