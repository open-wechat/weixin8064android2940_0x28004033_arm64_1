package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f340403a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f340404b;

    /* renamed from: c, reason: collision with root package name */
    public final y f340405c;

    public z(String mediaId, WeakReference weakReference, y state) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(state, "state");
        this.f340403a = mediaId;
        this.f340404b = weakReference;
        this.f340405c = state;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
            return true;
        }
        if (!(obj instanceof z)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
            return false;
        }
        z zVar = (z) obj;
        if (!kotlin.jvm.internal.o.b(this.f340403a, zVar.f340403a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f340404b, zVar.f340404b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
            return false;
        }
        y yVar = this.f340405c;
        y yVar2 = zVar.f340405c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
        return yVar == yVar2;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
        int iHashCode = this.f340403a.hashCode() * 31;
        WeakReference weakReference = this.f340404b;
        int iHashCode2 = ((iHashCode + (weakReference == null ? 0 : weakReference.hashCode())) * 31) + this.f340405c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
        String str = "ThumbResult(mediaId=" + this.f340403a + ", bitmap=" + this.f340404b + ", state=" + this.f340405c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ThumbResult");
        return str;
    }
}
