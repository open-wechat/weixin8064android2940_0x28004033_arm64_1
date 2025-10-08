package r40;

import com.tencent.mm.plugin.location.model.LocationInfo;
import java.util.Set;

/* loaded from: classes2.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Set f341893a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f341894b;

    /* renamed from: c, reason: collision with root package name */
    public final LocationInfo f341895c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f341896d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f341897e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f341898f;

    public m0(Set firstLineMenuItemSet, Set secondLineMenuItemSet, LocationInfo locationInfo, boolean z16, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(firstLineMenuItemSet, "firstLineMenuItemSet");
        kotlin.jvm.internal.o.g(secondLineMenuItemSet, "secondLineMenuItemSet");
        kotlin.jvm.internal.o.g(locationInfo, "locationInfo");
        this.f341893a = firstLineMenuItemSet;
        this.f341894b = secondLineMenuItemSet;
        this.f341895c = locationInfo;
        this.f341896d = z16;
        this.f341897e = lVar;
        this.f341898f = lVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.o.b(this.f341893a, m0Var.f341893a) && kotlin.jvm.internal.o.b(this.f341894b, m0Var.f341894b) && kotlin.jvm.internal.o.b(this.f341895c, m0Var.f341895c) && this.f341896d == m0Var.f341896d && kotlin.jvm.internal.o.b(this.f341897e, m0Var.f341897e) && kotlin.jvm.internal.o.b(this.f341898f, m0Var.f341898f);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f341893a.hashCode() * 31) + this.f341894b.hashCode()) * 31) + this.f341895c.hashCode()) * 31) + Boolean.hashCode(this.f341896d)) * 31;
        di5.l lVar = this.f341897e;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        di5.l lVar2 = this.f341898f;
        return iHashCode2 + (lVar2 != null ? lVar2.hashCode() : 0);
    }

    public String toString() {
        return "POIMoreActionSheetMenuConfig(firstLineMenuItemSet=" + this.f341893a + ", secondLineMenuItemSet=" + this.f341894b + ", locationInfo=" + this.f341895c + ", showRecentForward=" + this.f341896d + ", onMenuItemClickCallback=" + this.f341897e + ", onRecentForwardItemClickCallback=" + this.f341898f + ')';
    }
}
