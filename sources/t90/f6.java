package t90;

import com.tencent.mm.autogen.events.SnsTimelineUIStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum f6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362485d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
    }

    f6() {
    }

    public static f6 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        f6 f6Var = (f6) Enum.valueOf(f6.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        return f6Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static f6[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        f6[] f6VarArr = (f6[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        return f6VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        Object obj = this.f362485d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f362485d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                        e6 e6Var = new e6();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                        this.f362485d = e6Var;
                        obj = e6Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                    throw th6;
                }
            }
        }
        e6 e6Var2 = (e6) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        return e6Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        if (Objects.equals(obj, SnsTimelineUIStatusEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        String strConcat = "provider ".concat(e6.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.listener.SnsTimelineUIStatusListenerProvider");
        return strConcat;
    }
}
