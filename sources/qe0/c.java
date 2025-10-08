package qe0;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c extends a {

    /* renamed from: b, reason: collision with root package name */
    public final l f335843b;

    /* renamed from: c, reason: collision with root package name */
    public final h f335844c;

    /* renamed from: d, reason: collision with root package name */
    public final gf0.d f335845d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f335846e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l type, h brushType, gf0.d dVar, ArrayList arrayList, int i16, kotlin.jvm.internal.i iVar) {
        super(type);
        dVar = (i16 & 4) != 0 ? null : dVar;
        arrayList = (i16 & 8) != 0 ? null : arrayList;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(brushType, "brushType");
        this.f335843b = type;
        this.f335844c = brushType;
        this.f335845d = dVar;
        this.f335846e = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f335843b == cVar.f335843b && this.f335844c == cVar.f335844c && kotlin.jvm.internal.o.b(this.f335845d, cVar.f335845d) && kotlin.jvm.internal.o.b(this.f335846e, cVar.f335846e);
    }

    public int hashCode() {
        int iHashCode = ((this.f335843b.hashCode() * 31) + this.f335844c.hashCode()) * 31;
        gf0.d dVar = this.f335845d;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        ArrayList arrayList = this.f335846e;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "BrushEditData(type=" + this.f335843b + ", brushType=" + this.f335844c + ", item=" + this.f335845d + ", itemList=" + this.f335846e + ')';
    }
}
