package jn0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public Integer f281382a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f281383b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f281384c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f281385d;

    public b(Integer num, Integer num2, Integer num3, Boolean bool, int i16, i iVar) {
        num = (i16 & 1) != 0 ? 0 : num;
        num2 = (i16 & 2) != 0 ? 0 : num2;
        num3 = (i16 & 4) != 0 ? 0 : num3;
        bool = (i16 & 8) != 0 ? null : bool;
        this.f281382a = num;
        this.f281383b = num2;
        this.f281384c = num3;
        this.f281385d = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f281382a, bVar.f281382a) && o.b(this.f281383b, bVar.f281383b) && o.b(this.f281384c, bVar.f281384c) && o.b(this.f281385d, bVar.f281385d);
    }

    public int hashCode() {
        Integer num = this.f281382a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f281383b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f281384c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.f281385d;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "FpsConfigItem(lowerFps=" + this.f281382a + ", upperFps=" + this.f281383b + ", curFps=" + this.f281384c + ", useFixMode=" + this.f281385d + ')';
    }
}
