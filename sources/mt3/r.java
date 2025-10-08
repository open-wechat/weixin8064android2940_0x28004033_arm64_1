package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f306801a;

    /* renamed from: b, reason: collision with root package name */
    public final int f306802b;

    /* renamed from: c, reason: collision with root package name */
    public final int f306803c;

    public r(String str, int i16, int i17) {
        this.f306801a = str;
        this.f306802b = i16;
        this.f306803c = i17;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getState", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        SnsMethodCalculate.markEndTimeMs("getState", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        return this.f306802b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
            return true;
        }
        if (!(obj instanceof r)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
            return false;
        }
        r rVar = (r) obj;
        if (!kotlin.jvm.internal.o.b(this.f306801a, rVar.f306801a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
            return false;
        }
        if (this.f306802b != rVar.f306802b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
            return false;
        }
        int i16 = this.f306803c;
        int i17 = rVar.f306803c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        String str = this.f306801a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f306802b)) * 31) + Integer.hashCode(this.f306803c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        String str = "AdDownloadData(appId=" + this.f306801a + ", state=" + this.f306802b + ", progress=" + this.f306803c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdDownloadData");
        return str;
    }

    public /* synthetic */ r(String str, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i18 & 4) != 0 ? 0 : i17);
    }
}
