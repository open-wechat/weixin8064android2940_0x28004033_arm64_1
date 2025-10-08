package x74;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f421318a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f421319b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f421320c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f421321d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f421322e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f421323f;

    /* renamed from: g, reason: collision with root package name */
    public String f421324g;

    public f(boolean z16, boolean z17, boolean z18, Map extInfo, Map activeSessionExtInfo, Map activeSessionExtInfo2, String str, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        z18 = (i16 & 4) != 0 ? false : z18;
        extInfo = (i16 & 8) != 0 ? new LinkedHashMap() : extInfo;
        activeSessionExtInfo = (i16 & 16) != 0 ? new LinkedHashMap() : activeSessionExtInfo;
        activeSessionExtInfo2 = (i16 & 32) != 0 ? new LinkedHashMap() : activeSessionExtInfo2;
        str = (i16 & 64) != 0 ? null : str;
        o.g(extInfo, "extInfo");
        o.g(activeSessionExtInfo, "activeSessionExtInfo");
        o.g(activeSessionExtInfo2, "activeSessionExtInfo2");
        this.f421318a = z16;
        this.f421319b = z17;
        this.f421320c = z18;
        this.f421321d = extInfo;
        this.f421322e = activeSessionExtInfo;
        this.f421323f = activeSessionExtInfo2;
        this.f421324g = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f421318a == fVar.f421318a && this.f421319b == fVar.f421319b && this.f421320c == fVar.f421320c && o.b(this.f421321d, fVar.f421321d) && o.b(this.f421322e, fVar.f421322e) && o.b(this.f421323f, fVar.f421323f) && o.b(this.f421324g, fVar.f421324g);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.f421318a) * 31) + Boolean.hashCode(this.f421319b)) * 31) + Boolean.hashCode(this.f421320c)) * 31) + this.f421321d.hashCode()) * 31) + this.f421322e.hashCode()) * 31) + this.f421323f.hashCode()) * 31;
        String str = this.f421324g;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TingItemSessionExt(consumed=" + this.f421318a + ", enter=" + this.f421319b + ", isHalfScreen=" + this.f421320c + ", extInfo=" + this.f421321d + ", activeSessionExtInfo=" + this.f421322e + ", activeSessionExtInfo2=" + this.f421323f + ", listenId=" + this.f421324g + ')';
    }
}
