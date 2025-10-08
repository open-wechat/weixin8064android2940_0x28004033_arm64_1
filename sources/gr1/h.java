package gr1;

import java.util.HashSet;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f255489a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f255490b;

    public h(String key, HashSet set, int i16, i iVar) {
        set = (i16 & 2) != 0 ? new HashSet() : set;
        o.g(key, "key");
        o.g(set, "set");
        this.f255489a = key;
        this.f255490b = set;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f255489a, hVar.f255489a) && o.b(this.f255490b, hVar.f255490b);
    }

    public int hashCode() {
        return (this.f255489a.hashCode() * 31) + this.f255490b.hashCode();
    }

    public String toString() {
        return "ReportUniqueInfo(key=" + this.f255489a + ", set=" + this.f255490b + ')';
    }
}
