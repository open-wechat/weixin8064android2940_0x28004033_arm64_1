package qp2;

import wq4.hu;

/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f338744a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f338745b;

    /* renamed from: c, reason: collision with root package name */
    public final hu f338746c;

    public g(Integer num, Integer num2, hu huVar) {
        this.f338744a = num;
        this.f338745b = num2;
        this.f338746c = huVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f338744a, gVar.f338744a) && kotlin.jvm.internal.o.b(this.f338745b, gVar.f338745b) && kotlin.jvm.internal.o.b(this.f338746c, gVar.f338746c);
    }

    public int hashCode() {
        Integer num = this.f338744a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f338745b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        hu huVar = this.f338746c;
        return iHashCode2 + (huVar != null ? huVar.hashCode() : 0);
    }

    public String toString() {
        return "CgiProfileData(reqSize=" + this.f338744a + ", respSize=" + this.f338745b + ", profile=" + this.f338746c + ')';
    }
}
