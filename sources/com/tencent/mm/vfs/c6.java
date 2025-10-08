package com.tencent.mm.vfs;

import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class c6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f199559a;

    /* renamed from: b, reason: collision with root package name */
    public final String f199560b;

    /* renamed from: c, reason: collision with root package name */
    public final int f199561c;

    /* renamed from: d, reason: collision with root package name */
    public final int f199562d;

    /* renamed from: e, reason: collision with root package name */
    public final u f199563e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f199564f;

    /* renamed from: g, reason: collision with root package name */
    public final List f199565g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f199566h;

    /* renamed from: i, reason: collision with root package name */
    public final List f199567i;

    public c6(String name, String dirName, int i16, int i17, u cleanPolicy, Map map, List list, di5.l lVar, List list2) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(dirName, "dirName");
        kotlin.jvm.internal.o.g(cleanPolicy, "cleanPolicy");
        this.f199559a = name;
        this.f199560b = dirName;
        this.f199561c = i16;
        this.f199562d = i17;
        this.f199563e = cleanPolicy;
        this.f199564f = map;
        this.f199565g = list;
        this.f199566h = lVar;
        this.f199567i = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        return kotlin.jvm.internal.o.b(this.f199559a, c6Var.f199559a) && kotlin.jvm.internal.o.b(this.f199560b, c6Var.f199560b) && this.f199561c == c6Var.f199561c && this.f199562d == c6Var.f199562d && kotlin.jvm.internal.o.b(this.f199563e, c6Var.f199563e) && kotlin.jvm.internal.o.b(this.f199564f, c6Var.f199564f) && kotlin.jvm.internal.o.b(this.f199565g, c6Var.f199565g) && kotlin.jvm.internal.o.b(this.f199566h, c6Var.f199566h) && kotlin.jvm.internal.o.b(this.f199567i, c6Var.f199567i);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f199559a.hashCode() * 31) + this.f199560b.hashCode()) * 31) + Integer.hashCode(this.f199561c)) * 31) + Integer.hashCode(this.f199562d)) * 31) + this.f199563e.hashCode()) * 31;
        Map map = this.f199564f;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List list = this.f199565g;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        di5.l lVar = this.f199566h;
        int iHashCode4 = (iHashCode3 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        List list2 = this.f199567i;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "StorageConfig(name=" + this.f199559a + ", dirName=" + this.f199560b + ", flags=" + this.f199561c + ", tag=" + this.f199562d + ", cleanPolicy=" + this.f199563e + ", env=" + this.f199564f + ", paths=" + this.f199565g + ", wrapper=" + this.f199566h + ", noCleanPaths=" + this.f199567i + ')';
    }
}
