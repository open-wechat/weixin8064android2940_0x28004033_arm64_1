package pq3;

import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f330063d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
    }

    s2() {
    }

    public static s2 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        s2 s2Var = (s2) Enum.valueOf(s2.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        return s2Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static s2[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        s2[] s2VarArr = (s2[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        return s2VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        Object obj = this.f330063d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f330063d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                        r2 r2Var = new r2();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                        this.f330063d = r2Var;
                        obj = r2Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                    throw th6;
                }
            }
        }
        r2 r2Var2 = (r2) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        return r2Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        if (Objects.equals(obj, PostSyncTaskEvent.class)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        String strConcat = "provider ".concat(r2.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.PostSnsAsyncTaskListenerProvider");
        return strConcat;
    }
}
