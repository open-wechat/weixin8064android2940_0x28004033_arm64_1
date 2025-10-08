package gp0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: f, reason: collision with root package name */
    public static final k f255111f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f255112g;

    /* renamed from: a, reason: collision with root package name */
    public final String f255113a;

    /* renamed from: b, reason: collision with root package name */
    public final String f255114b;

    /* renamed from: c, reason: collision with root package name */
    public final String f255115c;

    /* renamed from: d, reason: collision with root package name */
    public final int f255116d;

    /* renamed from: e, reason: collision with root package name */
    public final lo0.i f255117e;

    static {
        lo0.i iVar = lo0.i.f298887f;
        f255111f = new k("NONE", "NONE", "NONE", Integer.MIN_VALUE, iVar);
        f255112g = new k("DIVIDER", "DIVIDER", "DIVIDER", Integer.MIN_VALUE, iVar);
    }

    public k(String filterID, String filterName, String previewImageURL, int i16, lo0.i materialLoadState) {
        o.g(filterID, "filterID");
        o.g(filterName, "filterName");
        o.g(previewImageURL, "previewImageURL");
        o.g(materialLoadState, "materialLoadState");
        this.f255113a = filterID;
        this.f255114b = filterName;
        this.f255115c = previewImageURL;
        this.f255116d = i16;
        this.f255117e = materialLoadState;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return o.b(this.f255113a, kVar.f255113a) && o.b(this.f255114b, kVar.f255114b) && o.b(this.f255115c, kVar.f255115c) && this.f255116d == kVar.f255116d && this.f255117e == kVar.f255117e;
    }

    public int hashCode() {
        return (((((((this.f255113a.hashCode() * 31) + this.f255114b.hashCode()) * 31) + this.f255115c.hashCode()) * 31) + Integer.hashCode(this.f255116d)) * 31) + this.f255117e.hashCode();
    }

    public String toString() {
        return "FilterInfo(filterID=" + this.f255113a + ", filterName=" + this.f255114b + ", previewImageURL=" + this.f255115c + ", categoryID=" + this.f255116d + ", materialLoadState=" + this.f255117e + ')';
    }
}
