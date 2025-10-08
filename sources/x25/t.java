package x25;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class t extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final x f419639b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f419640c;

    /* renamed from: d, reason: collision with root package name */
    public List f419641d;

    public t(x queryActionResult, HashMap resultMap, List itemList) {
        kotlin.jvm.internal.o.g(queryActionResult, "queryActionResult");
        kotlin.jvm.internal.o.g(resultMap, "resultMap");
        kotlin.jvm.internal.o.g(itemList, "itemList");
        this.f419639b = queryActionResult;
        this.f419640c = resultMap;
        this.f419641d = itemList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f419639b, tVar.f419639b) && kotlin.jvm.internal.o.b(this.f419640c, tVar.f419640c) && kotlin.jvm.internal.o.b(this.f419641d, tVar.f419641d);
    }

    public int hashCode() {
        return (((this.f419639b.hashCode() * 31) + this.f419640c.hashCode()) * 31) + this.f419641d.hashCode();
    }

    public String toString() {
        return "SearchEndAction(queryActionResult=" + this.f419639b + ", resultMap=" + this.f419640c + ", itemList=" + this.f419641d + ')';
    }
}
