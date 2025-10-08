package r40;

import com.tencent.mm.plugin.location.model.LocationInfo;

/* loaded from: classes2.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final LocationInfo f341881a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationInfo f341882b;

    /* renamed from: c, reason: collision with root package name */
    public final long f341883c;

    /* renamed from: d, reason: collision with root package name */
    public final String f341884d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f341885e;

    public k0(LocationInfo poiLocationInfo, LocationInfo userLocationInfo, long j16, String msgTalkerName, boolean z16) {
        kotlin.jvm.internal.o.g(poiLocationInfo, "poiLocationInfo");
        kotlin.jvm.internal.o.g(userLocationInfo, "userLocationInfo");
        kotlin.jvm.internal.o.g(msgTalkerName, "msgTalkerName");
        this.f341881a = poiLocationInfo;
        this.f341882b = userLocationInfo;
        this.f341883c = j16;
        this.f341884d = msgTalkerName;
        this.f341885e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.o.b(this.f341881a, k0Var.f341881a) && kotlin.jvm.internal.o.b(this.f341882b, k0Var.f341882b) && this.f341883c == k0Var.f341883c && kotlin.jvm.internal.o.b(this.f341884d, k0Var.f341884d) && this.f341885e == k0Var.f341885e;
    }

    public int hashCode() {
        return (((((((this.f341881a.hashCode() * 31) + this.f341882b.hashCode()) * 31) + Long.hashCode(this.f341883c)) * 31) + this.f341884d.hashCode()) * 31) + Boolean.hashCode(this.f341885e);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("poi:");
        LocationInfo locationInfo = this.f341881a;
        sb6.append(locationInfo.f135923p);
        sb6.append(',');
        sb6.append(locationInfo.f135920m);
        sb6.append(",[");
        sb6.append(locationInfo.f135915e);
        sb6.append(',');
        sb6.append(locationInfo.f135916f);
        sb6.append("]; user:[");
        LocationInfo locationInfo2 = this.f341882b;
        sb6.append(locationInfo2.f135915e);
        sb6.append(',');
        sb6.append(locationInfo2.f135916f);
        sb6.append("]; isNearbyPoi:");
        sb6.append(this.f341885e);
        return sb6.toString();
    }
}
