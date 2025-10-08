package pq3;

import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum u2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f330077d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
    }

    u2() {
    }

    public static u2 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        u2 u2Var = (u2) Enum.valueOf(u2.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        return u2Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static u2[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        u2[] u2VarArr = (u2[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        return u2VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        Object obj = this.f330077d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f330077d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                        t2 t2Var = new t2();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                        this.f330077d = t2Var;
                        obj = t2Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                    throw th6;
                }
            }
        }
        t2 t2Var2 = (t2) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        return t2Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        if (Objects.equals(obj, PostSnsTagMemberOptionEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        String strConcat = "provider ".concat(t2.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListenerProvider");
        return strConcat;
    }
}
