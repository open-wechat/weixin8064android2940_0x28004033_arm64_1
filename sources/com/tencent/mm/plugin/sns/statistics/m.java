package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f155151d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
    }

    m() {
    }

    public static m valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        m mVar = (m) Enum.valueOf(m.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        return mVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static m[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        m[] mVarArr = (m[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        return mVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        Object obj = this.f155151d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f155151d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                        l lVar = new l();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                        this.f155151d = lVar;
                        obj = lVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                    throw th6;
                }
            }
        }
        l lVar2 = (l) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        return lVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        if (Objects.equals(obj, AggressiveCleanCacheEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        String strConcat = "provider ".concat(l.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListenerProvider");
        return strConcat;
    }
}
