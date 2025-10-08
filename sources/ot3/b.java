package ot3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f322330a;

    /* renamed from: b, reason: collision with root package name */
    public final int f322331b;

    /* renamed from: c, reason: collision with root package name */
    public final String f322332c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f322333d;

    public b(int i16, int i17, String errMsg, Object obj) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f322330a = i16;
        this.f322331b = i17;
        this.f322332c = errMsg;
        this.f322333d = obj;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getErrCode", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        SnsMethodCalculate.markEndTimeMs("getErrCode", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        return this.f322331b;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getErrType", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        SnsMethodCalculate.markEndTimeMs("getErrType", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        return this.f322330a;
    }

    public final Object c() {
        SnsMethodCalculate.markStartTimeMs("getResp", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        SnsMethodCalculate.markEndTimeMs("getResp", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        return this.f322333d;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
            return false;
        }
        b bVar = (b) obj;
        if (this.f322330a != bVar.f322330a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
            return false;
        }
        if (this.f322331b != bVar.f322331b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f322332c, bVar.f322332c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f322333d, bVar.f322333d);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        int iHashCode = ((((Integer.hashCode(this.f322330a) * 31) + Integer.hashCode(this.f322331b)) * 31) + this.f322332c.hashCode()) * 31;
        Object obj = this.f322333d;
        int iHashCode2 = iHashCode + (obj == null ? 0 : obj.hashCode());
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        String str = "CgiResult(errType=" + this.f322330a + ", errCode=" + this.f322331b + ", errMsg=" + this.f322332c + ", resp=" + this.f322333d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        return str;
    }
}
