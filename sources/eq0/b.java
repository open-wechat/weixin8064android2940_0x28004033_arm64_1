package eq0;

import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f223070a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f223071b;

    public b(boolean z16, LinkedList titleList) {
        o.g(titleList, "titleList");
        this.f223070a = z16;
        this.f223071b = titleList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f223070a == bVar.f223070a && o.b(this.f223071b, bVar.f223071b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f223070a) * 31) + this.f223071b.hashCode();
    }

    public String toString() {
        return "RecommendResult(showTitle=" + this.f223070a + ", titleList=" + this.f223071b + ')';
    }
}
