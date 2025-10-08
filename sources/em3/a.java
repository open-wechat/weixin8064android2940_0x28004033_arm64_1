package em3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final FinderObject f222087a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f222088b;

    public a(FinderObject finderObject, boolean z16) {
        this.f222087a = finderObject;
        this.f222088b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f222087a, aVar.f222087a) && this.f222088b == aVar.f222088b;
    }

    public int hashCode() {
        FinderObject finderObject = this.f222087a;
        return ((finderObject == null ? 0 : finderObject.hashCode()) * 31) + Boolean.hashCode(this.f222088b);
    }

    public String toString() {
        return "FinderObjectDesc(finderObject=" + this.f222087a + ", unAvailable=" + this.f222088b + ')';
    }
}
