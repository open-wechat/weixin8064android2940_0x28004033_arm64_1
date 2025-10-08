package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum j5 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f154567d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
    }

    j5() {
    }

    public static j5 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        j5 j5Var = (j5) Enum.valueOf(j5.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        return j5Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static j5[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        j5[] j5VarArr = (j5[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        return j5VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        Object obj = this.f154567d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f154567d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                        l4 l4Var = new l4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                        this.f154567d = l4Var;
                        obj = l4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                    throw th6;
                }
            }
        }
        l4 l4Var2 = (l4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        return l4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = h5.f154452a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                return list;
            case "onProcess":
                List list2 = i5.f154538a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        if (Objects.equals(obj, cv4.a.ASYNC)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        String strConcat = "provider ".concat(l4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.SnsCoreProvider");
        return strConcat;
    }
}
