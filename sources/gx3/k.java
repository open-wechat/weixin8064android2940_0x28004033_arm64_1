package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f256874a;

    /* renamed from: b, reason: collision with root package name */
    public int f256875b;

    /* renamed from: c, reason: collision with root package name */
    public int f256876c;

    public k(int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? 0 : i16;
        i17 = (i19 & 2) != 0 ? 0 : i17;
        i18 = (i19 & 4) != 0 ? 0 : i18;
        this.f256874a = i16;
        this.f256875b = i17;
        this.f256876c = i18;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getLoaderQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
        int i16 = this.f256876c;
        SnsMethodCalculate.markEndTimeMs("getLoaderQueueSize", "com.tencent.mm.plugin.sns.report.QueueSize");
        return i16;
    }

    public final String b() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("toReport", "com.tencent.mm.plugin.sns.report.QueueSize");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pendingQueueSize", this.f256874a);
        jSONObject.put("downloadingQueueSize", this.f256875b);
        String strA = s0.a(jSONObject);
        SnsMethodCalculate.markEndTimeMs("toReport", "com.tencent.mm.plugin.sns.report.QueueSize");
        return strA;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.report.QueueSize");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.QueueSize");
            return true;
        }
        if (!(obj instanceof k)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.QueueSize");
            return false;
        }
        k kVar = (k) obj;
        if (this.f256874a != kVar.f256874a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.QueueSize");
            return false;
        }
        if (this.f256875b != kVar.f256875b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.QueueSize");
            return false;
        }
        int i16 = this.f256876c;
        int i17 = kVar.f256876c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.QueueSize");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.report.QueueSize");
        int iHashCode = (((Integer.hashCode(this.f256874a) * 31) + Integer.hashCode(this.f256875b)) * 31) + Integer.hashCode(this.f256876c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.report.QueueSize");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.report.QueueSize");
        String str = "[pending:" + this.f256874a + ", downloading:" + this.f256875b + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.report.QueueSize");
        return str;
    }
}
