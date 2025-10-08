package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f306850a;

    /* renamed from: b, reason: collision with root package name */
    public final long f306851b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONArray f306852c;

    public w(String respString, long j16, JSONArray attrArray) {
        kotlin.jvm.internal.o.g(respString, "respString");
        kotlin.jvm.internal.o.g(attrArray, "attrArray");
        this.f306850a = respString;
        this.f306851b = j16;
        this.f306852c = attrArray;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
            return true;
        }
        if (!(obj instanceof w)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
            return false;
        }
        w wVar = (w) obj;
        if (!kotlin.jvm.internal.o.b(this.f306850a, wVar.f306850a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
            return false;
        }
        if (this.f306851b != wVar.f306851b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f306852c, wVar.f306852c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
        int iHashCode = (((this.f306850a.hashCode() * 31) + Long.hashCode(this.f306851b)) * 31) + this.f306852c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
        String str = "LivingProductResp(respString=" + this.f306850a + ", productId=" + this.f306851b + ", attrArray=" + this.f306852c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
        return str;
    }
}
