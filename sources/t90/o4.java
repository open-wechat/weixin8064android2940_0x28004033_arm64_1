package t90;

import com.tencent.mm.autogen.events.FinderPostStatusEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum o4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362552d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
    }

    o4() {
    }

    public static o4 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        o4 o4Var = (o4) Enum.valueOf(o4.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        return o4Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static o4[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        o4[] o4VarArr = (o4[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        return o4VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        Object obj = this.f362552d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f362552d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                        n4 n4Var = new n4();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                        this.f362552d = n4Var;
                        obj = n4Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                    throw th6;
                }
            }
        }
        n4 n4Var2 = (n4) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        return n4Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        if (Objects.equals(obj, FinderPostStatusEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        String strConcat = "provider ".concat(n4.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.feature.sns.listener.FinderPostFinishListenerProvider");
        return strConcat;
    }
}
