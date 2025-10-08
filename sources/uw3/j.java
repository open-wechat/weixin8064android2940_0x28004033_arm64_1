package uw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum j implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f376493d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
    }

    j() {
    }

    public static j valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        j jVar = (j) Enum.valueOf(j.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        return jVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static j[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        j[] jVarArr = (j[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        return jVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        Object obj = this.f376493d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f376493d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                        i iVar = new i();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                        this.f376493d = iVar;
                        obj = iVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                    throw th6;
                }
            }
        }
        i iVar2 = (i) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        return iVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        if (Objects.equals(obj, "SnsAd")) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        String strConcat = "provider ".concat(i.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsnProvider");
        return strConcat;
    }
}
