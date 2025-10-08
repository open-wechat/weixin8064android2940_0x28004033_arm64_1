package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public enum k4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333788d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
    }

    k4() {
    }

    public static k4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        k4 k4Var = (k4) Enum.valueOf(k4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        return k4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static k4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        k4[] k4VarArr = (k4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        return k4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        Object obj = this.f333788d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f333788d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                        j4 j4Var = new j4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                        this.f333788d = j4Var;
                        obj = j4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                    throw th6;
                }
            }
        }
        j4 j4Var2 = (j4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        return j4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                return list;
            case "onProcess":
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        String strConcat = "provider ".concat(j4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.SnsAlbumRecordIndicatorServiceProvider");
        return strConcat;
    }
}
