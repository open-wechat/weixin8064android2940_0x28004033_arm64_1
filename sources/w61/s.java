package w61;

import java.util.Map;

/* loaded from: classes8.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final f51.d f389156a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f389157b;

    public s(f51.d errors, Map resultPack) {
        kotlin.jvm.internal.o.g(errors, "errors");
        kotlin.jvm.internal.o.g(resultPack, "resultPack");
        this.f389156a = errors;
        this.f389157b = resultPack;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f389156a, sVar.f389156a) && kotlin.jvm.internal.o.b(this.f389157b, sVar.f389157b);
    }

    public int hashCode() {
        return (this.f389156a.hashCode() * 31) + this.f389157b.hashCode();
    }

    public String toString() {
        return "SmCryptoOperateResult(errors=" + this.f389156a + ", resultPack=" + this.f389157b + ')';
    }

    public /* synthetic */ s(f51.d dVar, Map map, int i16, kotlin.jvm.internal.i iVar) {
        this(dVar, (i16 & 2) != 0 ? ph5.q0.f327432d : map);
    }
}
