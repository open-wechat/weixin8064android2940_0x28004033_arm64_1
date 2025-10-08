package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f340242a;

    /* renamed from: b, reason: collision with root package name */
    public final String f340243b;

    /* renamed from: c, reason: collision with root package name */
    public final y f340244c;

    public a0(String mediaId, String str, y state) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(state, "state");
        this.f340242a = mediaId;
        this.f340243b = str;
        this.f340244c = state;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        SnsMethodCalculate.markEndTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        return this.f340243b;
    }

    public final y b() {
        SnsMethodCalculate.markStartTimeMs("getState", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        SnsMethodCalculate.markEndTimeMs("getState", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        return this.f340244c;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
            return true;
        }
        if (!(obj instanceof a0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
            return false;
        }
        a0 a0Var = (a0) obj;
        if (!kotlin.jvm.internal.o.b(this.f340242a, a0Var.f340242a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f340243b, a0Var.f340243b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
            return false;
        }
        y yVar = this.f340244c;
        y yVar2 = a0Var.f340244c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        return yVar == yVar2;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        int iHashCode = this.f340242a.hashCode() * 31;
        String str = this.f340243b;
        int iHashCode2 = ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f340244c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        String str = "VideoResult(mediaId=" + this.f340242a + ", filePath=" + this.f340243b + ", state=" + this.f340244c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$VideoResult");
        return str;
    }
}
