package dc5;

import kotlin.jvm.internal.o;
import wq4.li1;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f210107a;

    /* renamed from: b, reason: collision with root package name */
    public final int f210108b;

    /* renamed from: c, reason: collision with root package name */
    public final String f210109c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f210110d;

    /* renamed from: e, reason: collision with root package name */
    public final li1 f210111e;

    public h(String cacheBusinessKey, int i16, String fromCommentScene, com.tencent.mm.protobuf.g gVar, li1 li1Var) {
        o.g(cacheBusinessKey, "cacheBusinessKey");
        o.g(fromCommentScene, "fromCommentScene");
        this.f210107a = cacheBusinessKey;
        this.f210108b = i16;
        this.f210109c = fromCommentScene;
        this.f210110d = gVar;
        this.f210111e = li1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f210107a, hVar.f210107a) && this.f210108b == hVar.f210108b && o.b(this.f210109c, hVar.f210109c) && o.b(this.f210110d, hVar.f210110d) && o.b(this.f210111e, hVar.f210111e);
    }

    public int hashCode() {
        int iHashCode = ((((this.f210107a.hashCode() * 31) + Integer.hashCode(this.f210108b)) * 31) + this.f210109c.hashCode()) * 31;
        com.tencent.mm.protobuf.g gVar = this.f210110d;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        li1 li1Var = this.f210111e;
        return iHashCode2 + (li1Var != null ? li1Var.hashCode() : 0);
    }

    public String toString() {
        return "LiveSquarePreloadExt(cacheBusinessKey=" + this.f210107a + ", commentScene=" + this.f210108b + ", fromCommentScene=" + this.f210109c + ", lastBuffer=" + this.f210110d + ", customPreloadConfig=" + this.f210111e + ')';
    }
}
