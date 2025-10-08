package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f154774d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
    }

    o0() {
    }

    public static o0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        o0 o0Var = (o0) Enum.valueOf(o0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        return o0Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static o0[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        o0[] o0VarArr = (o0[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        return o0VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        Object obj = this.f154774d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f154774d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                        n0 n0Var = new n0();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                        this.f154774d = n0Var;
                        obj = n0Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                    throw th6;
                }
            }
        }
        n0 n0Var2 = (n0) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        return n0Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        if (Objects.equals(obj, 208)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        String strConcat = "provider ".concat(n0.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEndProvider");
        return strConcat;
    }
}
