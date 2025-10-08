package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340373d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
    }

    r0() {
    }

    public static r0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        r0 r0Var = (r0) Enum.valueOf(r0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        return r0Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static r0[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        r0[] r0VarArr = (r0[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        return r0VarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        Object obj = this.f340373d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f340373d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                        q0 q0Var = new q0();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                        this.f340373d = q0Var;
                        obj = q0Var;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                    throw th6;
                }
            }
        }
        q0 q0Var2 = (q0) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        return q0Var2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        str.getClass();
        switch (str) {
            case "onProcess":
                List list = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                return list;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                return Void.class;
            case "accountAware":
                Boolean bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                return bool;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        if (Objects.equals(obj, "TimelineAdPushMsg")) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        String strConcat = "provider ".concat(q0.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiverProvider");
        return strConcat;
    }
}
