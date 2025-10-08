package sw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import zq.q;

/* loaded from: classes.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359425d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
    }

    f() {
    }

    public static f valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        f fVar = (f) Enum.valueOf(f.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        return fVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static f[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        f[] fVarArr = (f[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        return fVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        Object obj = this.f359425d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f359425d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                        e eVar = new e();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                        this.f359425d = eVar;
                        obj = eVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                    throw th6;
                }
            }
        }
        e eVar2 = (e) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        return eVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        String strConcat = "provider ".concat(e.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogicProvider");
        return strConcat;
    }
}
