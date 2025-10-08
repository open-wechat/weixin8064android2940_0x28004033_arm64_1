package cj5;

import java.util.Collection;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final kj5.o f24377a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f24378b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24379c;

    public z(kj5.o oVar, Collection collection, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(oVar, collection, (i16 & 4) != 0 ? oVar.f290768a == kj5.n.f290765f : z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.o.b(this.f24377a, zVar.f24377a) && kotlin.jvm.internal.o.b(this.f24378b, zVar.f24378b) && this.f24379c == zVar.f24379c;
    }

    public int hashCode() {
        return (((this.f24377a.hashCode() * 31) + this.f24378b.hashCode()) * 31) + Boolean.hashCode(this.f24379c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f24377a + ", qualifierApplicabilityTypes=" + this.f24378b + ", definitelyNotNull=" + this.f24379c + ')';
    }

    public z(kj5.o nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z16) {
        kotlin.jvm.internal.o.g(nullabilityQualifier, "nullabilityQualifier");
        kotlin.jvm.internal.o.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f24377a = nullabilityQualifier;
        this.f24378b = qualifierApplicabilityTypes;
        this.f24379c = z16;
    }
}
