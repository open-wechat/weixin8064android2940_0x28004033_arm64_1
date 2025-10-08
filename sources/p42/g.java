package p42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final f f324257a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f324258b;

    /* renamed from: c, reason: collision with root package name */
    public final kr2 f324259c;

    /* renamed from: d, reason: collision with root package name */
    public final ra f324260d;

    public g(f result, boolean z16, kr2 kr2Var, ra raVar) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f324257a = result;
        this.f324258b = z16;
        this.f324259c = kr2Var;
        this.f324260d = raVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f324257a == gVar.f324257a && this.f324258b == gVar.f324258b && kotlin.jvm.internal.o.b(this.f324259c, gVar.f324259c) && kotlin.jvm.internal.o.b(this.f324260d, gVar.f324260d);
    }

    public int hashCode() {
        int iHashCode = ((this.f324257a.hashCode() * 31) + Boolean.hashCode(this.f324258b)) * 31;
        kr2 kr2Var = this.f324259c;
        int iHashCode2 = (iHashCode + (kr2Var == null ? 0 : kr2Var.hashCode())) * 31;
        ra raVar = this.f324260d;
        return iHashCode2 + (raVar != null ? raVar.hashCode() : 0);
    }

    public String toString() {
        return "RenderResultWrapper(result=" + this.f324257a + ", hasInit=" + this.f324258b + ", showInfo=" + this.f324259c + ", ctrInfo=" + this.f324260d + ')';
    }
}
