package ds3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f215838a;

    /* renamed from: b, reason: collision with root package name */
    public final long f215839b;

    /* renamed from: c, reason: collision with root package name */
    public final long f215840c;

    /* renamed from: d, reason: collision with root package name */
    public final b f215841d;

    public c(String pkg, long j16, long j17, b bVar) {
        o.g(pkg, "pkg");
        this.f215838a = pkg;
        this.f215839b = j16;
        this.f215840c = j17;
        this.f215841d = bVar;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            return true;
        }
        if (!(obj instanceof c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            return false;
        }
        c cVar = (c) obj;
        if (!o.b(this.f215838a, cVar.f215838a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            return false;
        }
        if (this.f215839b != cVar.f215839b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            return false;
        }
        if (this.f215840c != cVar.f215840c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            return false;
        }
        boolean zB = o.b(this.f215841d, cVar.f215841d);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
        int iHashCode = ((((this.f215838a.hashCode() * 31) + Long.hashCode(this.f215839b)) * 31) + Long.hashCode(this.f215840c)) * 31;
        b bVar = this.f215841d;
        int iHashCode2 = iHashCode + (bVar == null ? 0 : bVar.hashCode());
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
        String str = "InstallPkgData(pkg=" + this.f215838a + ", startTime=" + this.f215839b + ", delayDuration=" + this.f215840c + ", action=" + this.f215841d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
        return str;
    }
}
